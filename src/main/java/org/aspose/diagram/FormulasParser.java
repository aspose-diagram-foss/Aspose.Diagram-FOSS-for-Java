package org.aspose.diagram;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class FormulasParser {
    private VariablesKeeper variables;
    private FunctionsKeeper functions;
    private OperatorsKeeper operators;

    // Constructor
    FormulasParser(VariablesKeeper variables) {
        this.variables = variables;
        this.functions = new FunctionsKeeper();
        this.operators = new OperatorsKeeper();
    }

    /**
     * Parsing of formula.
     */
    double parse(UnitFormulaErr ufe, double parentValue) {
        double dValue = Double.NaN;
        String formula = this.getClearFormula(ufe);
        if (formula.length() == 0 ||
                formula.equals(FormulaConst.NO_FORMULA) ||
                formula.equals(FormulaConst.INH)) {
            return parentValue;
        }
        try {
            dValue = this.parse(formula);
        } catch (Exception e) {
            return parentValue;
        }
        // protection from wrong parsing in case when some function not supported yet
        return Double.isNaN(dValue) ? parentValue : dValue;
    }

    /**
     * Parsing of formula returning a string.
     */
    String parseString(Shape shape, UnitFormulaErr ufe) {
        String dValue = "";
        String formula = this.getClearFormula(ufe);
        if (formula.length() == 0 ||
                formula.equals(FormulaConst.NO_FORMULA) ||
                formula.equals(FormulaConst.INH)) {
            return dValue;
        }
        try {
            dValue = this.parseString(shape, formula);
        } catch (Exception e) {
            return "";
        }
        // protection from wrong parsing in case when some function not supported yet
        return dValue;
    }

    private int getShapeUnit(Shape shape, String formula, int dotindex) {
        int unit = MeasureConst.UNDEFINED;

        String obj = formula.substring(0, dotindex);
        String name = formula.substring(dotindex + 1);
        switch (obj) {
            case "Prop":
                if (shape.getProps() != null) {
                    Prop prop = shape.getProps().getPropByName(name);
                    if (prop != null)
                        unit = prop.getValue().getUfev().getUnit();
                }
                break;
            case "User":
                if (shape.getProps() != null) {
                    User u = shape.getUsers().getUserByName(name);
                    if (u != null)
                        unit = u.getValue().getUfev().getUnit();
                }
                break;
        }

        return unit;
    }

    private int getUnit(Shape shape, String formula) {
        int unit = MeasureConst.UNDEFINED;

        int index = formula.indexOf("!");
        int dotindex = formula.indexOf(".");
        if (index != -1) {
            String name = formula.substring(0, index);
            if (shape.getPage() != null) {
                Shape s = shape.getPage().getShapes().getShape(name);
                if (dotindex != -1 && s != null) {
                    unit = getShapeUnit(shape, formula, dotindex);
                }
            }
        } else {
            if (dotindex != -1) {
                unit = getShapeUnit(shape, formula, dotindex);
            }
        }
        return unit;
    }

    private String parseString(Shape shape, String formula) {
        String result = "";
        if (variables.isContains(formula)) {
            Object v = variables.getValues().get(formula);
            if (v instanceof Integer) {
                return (int)v == BOOL.TRUE ? "True" : "False";
            } else if (v instanceof Double || v instanceof Long || v instanceof Integer) {
                return MiscUtils.doubleToString(((Number) v).doubleValue());
            } else {
                return (String) v;
            }
        }
        if (formula.startsWith("-") &&
                variables.isContains(formula.replaceFirst("^-+", ""))) {
            Object v = variables.getValues().get(formula.replaceFirst("^-+", ""));
            if (v instanceof String) {
                return (String) v;
            } else {
                return MiscUtils.doubleToString(((Number) v).doubleValue());
            }
        }
        String function = functions.getKnownFunction(formula);
        if (this.wholeStringIsFunction(formula)) {
            int unit = MeasureConst.UNDEFINED;
            String param = this.getStringWithFunctionParams(formula, function);
            String[] prms = param.split(",");
            if (function.equals("FORMAT")) {
                prms = new String[3];
                int idx = param.indexOf(',');
                if (idx != -1) {
                    prms[0] = param.substring(0, idx);
                    unit = getUnit(shape, prms[0]);
                    prms[1] = param.substring(idx + 1).trim().replace("\"", "");
                    prms[2] = MiscUtils.stringFromMeasure(unit);
                }
            }
            if (formula.indexOf('(') != -1)
                prms = getStringFromParams(formula, prms);

            String[] ps = this.getFunctionParamsFromLookupString(prms);
            return functions.calculateString(function, ps);
        }

        ArrayList<Object> values = new ArrayList<Object>();
        StringBuilder currentValue = new StringBuilder();
        for (int i = 0; i < formula.length(); i++) {
            if (formula.charAt(i) == '(') {
                int indCloseBracet = getIndexOfClosingBracet(formula, i);
                String exprInBrackets = formula.substring(i + 1, indCloseBracet);
                i = indCloseBracet;
                values.add(this.parse(exprInBrackets));
            } else if (i > 0 &&
                    operators.isOperator(Character.toString(formula.charAt(i))) &&
                    !operators.isOperator(Character.toString(formula.charAt(i - 1))) &&
                    formula.charAt(i - 1) != '(' &&
                    formula.charAt(i - 1) != 'E') {
                if (currentValue.length() > 0) {
                    values.add(currentValue.toString());
                }
                values.add(Character.toString(formula.charAt(i)));
                currentValue.setLength(0);
            } else {
                currentValue.append(formula.charAt(i));
            }
            function = functions.getKnownFunction(currentValue.toString());
            if (function.length() > 0) {
                int indCloseBracet = getIndexOfClosingBracet(formula, i + 1);
                String wholeStringFunction = function
                        + formula.substring(i + 1, indCloseBracet);
                String stringWithParams = getStringWithFunctionParams(wholeStringFunction, function);
                String[] prms = stringWithParams.split(",");
                if (stringWithParams.indexOf('(') != -1) {
                    prms = getStringFromParams(stringWithParams, prms);
                }

                String[] sPrms = this.getStringFunctionParams(prms);
                i = indCloseBracet;
                if (function.equals("IF") && sPrms.length == 3) {
                    if (MiscUtils.parseDouble(sPrms[0]) >= 1) {
                        result = sPrms[1];
                    } else {
                        result = sPrms[2];
                    }
                } else {
                    return functions.calculateString(function, sPrms);
                }
            }
        }
        if (currentValue.length() > 0) {
            String value = currentValue.toString().replace(".Value", "");
            int firstIndex = value.indexOf("\"&");
            int index = value.lastIndexOf("&\"");
            if (index != -1) {
                String[] strs = value.split("[&\\\"]");
                String[] fPrms = this.getStringFunctionParams(strs);
                for (String str : fPrms) {
                    result += str;
                }
            }
            values.add(currentValue.toString());
        }
        return result;
    }

    /**
     * Indicates whether the formula is simple or not.
     */
    static boolean isSimpleFormula(String formula) {
        if (formula.length() == 0) {
            return true;
        }

        String mm = formula.substring(0, formula.length() - 2);
        if (MiscUtils.isNumber(mm)) {
            return true;
        }

        if (mm.indexOf("User") != -1) {
            return true;
        }

        return false;
    }

    /**
     * Parsing of page formula.
     */
    static double parseFormula(String formula) {
        double value = 0;
        String[] f = formula.split(" ");
        if (f.length == 4) {
            if (f[1].equals("ft") && f[3].equals("in")) {
                value = MiscUtils.parseDouble(f[0]) * ConvertUtilCore.FEET_PER_INCH
                        + MiscUtils.parseDouble(f[2]);
            }
        } else if (f.length == 2) {
            if (f[1].equals("ft")) {
                value = MiscUtils.parseDouble(f[0]) * ConvertUtilCore.FEET_PER_INCH;
            } else if (f[1].equals("in")) {
                value = MiscUtils.parseDouble(f[0]);
            } else if (f[1].equals("pt")) {
                value = MiscUtils.parseDouble(f[0]) / ConvertUtilCore.POINTS_PER_INCH;
            }
        }
        return value;
    }

    private String getClearFormula(UnitFormulaErr ufe) {
        String formula = ufe.getF().replaceFirst("^=+", "");
        String unit = MeasureConst.getName(ufe.getUnit());
        formula = getStringWithFunctionParams(formula, "GUARD");
        int index = formula.indexOf("GUARD");
        if (index != -1) {
            formula = formula.substring(0, index) + formula.substring(index + 5);
        }
        index = formula.indexOf("IN");
        if (index > 0) {
            String before = formula.substring(index - 1, index);
            if (MiscUtils.isNumber(before)) {
                unit = "IN";
            }
        }
        if (MiscUtils.contains(formula, unit, false)) {
            if (unit.equals(FormulaConst.MM)) {
                String sValue = formula.substring(0, formula.indexOf(unit));
                String restFormula = formula.substring(formula.indexOf(unit) + unit.length());
                double dValue;
                try {
                    dValue = Double.parseDouble(sValue);
                    dValue = MathUtil.milimetersToInh(dValue);
                } catch (NumberFormatException ex) {
                    return formula.replace("&amp;", "&");
                }
                formula = dValue + restFormula;
            } else {
                if ((formula.toUpperCase().indexOf("MIN") != -1 && unit.toUpperCase().equals("IN"))
                        || unit.toUpperCase().equals("STR")) {
                    return formula.replace("&amp;", "&");
                }
                formula = formula.substring(0, formula.indexOf(unit)) + formula.substring(formula.indexOf(unit) + unit.length());
            }
        }
        return formula.replace("&amp;", "&");
    }

    private String getStringWithFunctionParams(String formula, String funcName) {
        if (formula.startsWith(funcName)) {
            formula = formula.substring(funcName.length());
            formula = getExpressionFromBracets(formula);
        }
        return formula;
    }

    private String getExpressionFromBracets(String expr) {
        int count = 0;
        int index = 0;
        String temp = "";
        if (expr.startsWith("(") && expr.endsWith(")")) {
            for (int i = 0; i < expr.length(); i++) {
                char ch = expr.charAt(i);
                if (ch == '(') {
                    count++;
                } else if (ch == ')') {
                    count--;
                }
                if (count == 0) {
                    temp = expr.substring(1, i);
                    index = i;
                    break;
                }
            }
        }
        return temp + expr.substring(index + 1);
    }

    private boolean wholeStringIsFunction(String formula) {
        String function = functions.getKnownFunction(formula);
        return function.length() > 0 && formula.indexOf(')') == formula.length() - 1;
    }

    static int getIndexOfClosingBracet(String formula, int indStartBracet) {
        int index = 0;
        int countOfBracet = 0;
        for (int i = indStartBracet; i < formula.length(); i++) {
            if (formula.charAt(i) == '(')
                countOfBracet++;
            if (formula.charAt(i) == ')')
                countOfBracet--;
            if (countOfBracet == 0) {
                index = i;
                break;
            }
        }
        return index;
    }

    double parse(String formula) {
        double result;
        try {
            result = Double.parseDouble(formula);
            return result;
        } catch (NumberFormatException ignored) {
        }
        if (variables.isContains(formula)) {
            return ((Number) variables.getValues().get(formula)).doubleValue();
        }
        if (formula.startsWith("-") &&
                variables.isContains(formula.replaceFirst("^-+", ""))) {
            return -((Number) variables.getValues().get(formula.replaceFirst("^-+", ""))).doubleValue();
        }
        String function = functions.getKnownFunction(formula);
        if (this.wholeStringIsFunction(formula)) {
            String[] prms = this.getStringWithFunctionParams(formula, function).split(",");
            if (formula.indexOf('(') != -1)
                prms = getStringFromParams(formula, prms);
            if (function.equals("LOOKUP") || function.equals("STRSAME")) {
                String[] ps = this.getFunctionParamsFromLookupString(prms);
                return functions.calculate(function, ps);
            } else {
                double[] doublePrms = this.getFunctionParamsFromString(prms);
                for (double v : doublePrms) {
                    if (Double.isNaN(v) && !function.equals("IF")) {
                        return Double.NaN;
                    }
                }
                return functions.calculate(function, doublePrms);
            }
        }

        ArrayList<Object> values = new ArrayList<Object>();
        StringBuilder currentValue = new StringBuilder();
        for (int i = 0; i < formula.length(); i++) {
            if (formula.charAt(i) == '(') {
                int indCloseBracet = getIndexOfClosingBracet(formula, i);
                String exprInBrackets = formula.substring(i + 1, indCloseBracet);
                i = indCloseBracet;
                values.add(this.parse(exprInBrackets));
            } else if (i > 0 &&
                    operators.isOperator(Character.toString(formula.charAt(i))) &&
                    !operators.isOperator(Character.toString(formula.charAt(i - 1))) &&
                    formula.charAt(i - 1) != '(' &&
                    formula.charAt(i - 1) != 'E') {
                if (currentValue.length() > 0) {
                    values.add(currentValue.toString().trim());
                }
                values.add(Character.toString(formula.charAt(i)).trim());
                currentValue.setLength(0);
            } else {
                currentValue.append(formula.charAt(i));
            }
            function = functions.getKnownFunction(currentValue.toString());
            if (function.length() > 0) {
                int indCloseBracet = getIndexOfClosingBracet(formula, i + 1);
                String wholeStringFunction = function
                        + formula.substring(i + 1, indCloseBracet);
                String stringWithParams = getStringWithFunctionParams(wholeStringFunction, function);
                String[] prms = stringWithParams.split(",");
                if (stringWithParams.indexOf('(') != -1) {
                    prms = getStringFromParams(stringWithParams, prms);
                }

                if (function.equals("LOOKUP")) {
                    String[] ps = this.getFunctionParamsFromLookupString(prms);
                    i = indCloseBracet;
                    values.add(functions.calculate(function, ps));
                } else {
                    double[] doublePrms = this.getFunctionParamsFromString(prms);
                    i = indCloseBracet;
                    values.add(functions.calculate(function, doublePrms));
                }
                currentValue.setLength(0);
            }
        }
        if (currentValue.length() > 0)
            values.add(currentValue.toString().trim());
        return reCalculate(values);
    }

    private String[] getStringFromParams(String stringWithParams, String[] prms) {
        int count = 0;
        String item = "";
        ArrayList<String> list = new ArrayList<String>();
        for (int i = 0; i < prms.length; i++) {
            count += getBracketCountOfString(prms[i]);
            if (count == 0) {
                item += prms[i];
                list.add(item);
                item = "";
            } else {
                item += prms[i] + ',';
            }
        }
        String[] outs = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            outs[i] = list.get(i);
        }
        return outs;
    }

    private int getBracketCountOfString(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(') {
                count++;
            } else if (str.charAt(i) == ')') {
                count--;
            }
        }
        return count;
    }

    private String[] getStringFunctionParams(String[] prms) {
        String[] result = new String[prms.length];
        for (int i = 0; i < prms.length; i++) {
            if (variables.isContains(prms[i])) {
                Object prm = variables.getValues().get(prms[i]);
                if (prm instanceof Integer) {
                    result[i] = ((int) prm) == BOOL.TRUE ? "1" : "0";
                } else if (prm instanceof Double || prm instanceof Long || prm instanceof Integer) {
                    result[i] = MiscUtils.doubleToString(((Number) prm).doubleValue());
                } else {
                    result[i] = (String) prm;
                }
            } else if (variables.isContains(prms[i] + ".Value")) {
                Object prm = variables.getValues().get(prms[i] + ".Value");
                if (prm instanceof Integer) {
                    result[i] = ((int) prm) == BOOL.TRUE ? "1" : "0";
                } else if (prm instanceof Double || prm instanceof Long || prm instanceof Integer) {
                    result[i] = MiscUtils.doubleToString(((Number) prm).doubleValue());
                } else {
                    result[i] = (String) prm;
                }
            } else {
                if (this.wholeStringIsFunction(prms[i])) {
                    String value = prms[i].replace(".Value", "");
                    String function = functions.getKnownFunction(value);
                    String[] prmss = this.getStringWithFunctionParams(value, function).split(",");
                    for (int j = 0; j < prmss.length; j++) {
                        if (variables.isContains(prmss[j])) {
                            Object prm = variables.getValues().get(prmss[j]);
                            if (prm instanceof Integer) {
                                prmss[j] = ((int) prm) == BOOL.TRUE ? "1" : "0";
                            } else if (prm instanceof Double || prm instanceof Long || prm instanceof Integer) {
                                prmss[j] = MiscUtils.doubleToString(((Number) prm).doubleValue());
                            } else {
                                prmss[j] = (String) prm;
                            }
                        }
                    }
                    result[i] = MiscUtils.doubleToString(functions.refresh(function, prmss));
                } else if (prms[i].indexOf(".Value") != -1) {
                    String value = prms[i].replace(".Value", "");
                    if (variables.isContains(value)) {
                        Object prm = variables.getValues().get(value);
                        if (prm instanceof Integer) {
                            result[i] = ((int) prm) == BOOL.TRUE ? "1" : "0";
                        } else if (prm instanceof Double || prm instanceof Long || prm instanceof Integer) {
                            result[i] = MiscUtils.doubleToString(((Number) prm).doubleValue());
                        } else {
                            result[i] = (String) prm;
                        }
                    } else {
                        result[i] = prms[i];
                    }
                } else {
                    result[i] = prms[i].replace("\"", "");
                }
            }
        }
        return result;
    }

    private String[] getFunctionParamsFromLookupString(String[] prms) {
        String[] result = new String[prms.length];
        for (int i = 0; i < prms.length; i++) {
            if (variables.isContains(prms[i])) {
                Object prm = variables.getValues().get(prms[i]);
                if (prm instanceof Integer) {
                    result[i] = ((int) prm) == BOOL.TRUE ? "1" : "0";
                } else if (prm instanceof Double || prm instanceof Long || prm instanceof Integer) {
                    result[i] = MiscUtils.doubleToString(((Number) prm).doubleValue());
                } else {
                    result[i] = (String) prm;
                }
            } else {
                result[i] = prms[i].trim().replace("\"", "");
            }
        }
        return result;
    }

    private double[] getFunctionParamsFromString(String[] prms) {
        double[] result = new double[prms.length];
        for (int i = 0; i < prms.length; i++) {
            try {
                result[i] = Double.parseDouble(prms[i]);
            } catch (NumberFormatException e) {
                if (variables.isContains(prms[i])) {
                    Object val = variables.getValues().get(prms[i]);
                    if (val instanceof Integer) {
                        result[i] = ((int) val) == BOOL.TRUE ? 1 : 0;
                    } else {
                        result[i] = ((Number) val).doubleValue();
                    }
                } else {
                    result[i] = this.parse(prms[i]);
                }
            }
        }
        return result;
    }

    private double reCalculate(ArrayList<Object> values) {
        boolean isDiv = false;
        if (values.size() == 1) {
            return this.parseOneValue(values, 0);
        }
        if (values.size() < 3 || !MiscUtils.isOdd(values.size())) {
            if (values.size() == 2 && "SETATREF".equals(values.get(1))) {
                return (double) values.get(0);
            } else if (values.size() == 2 && "-".equals(values.get(1))) {
                return -((double) values.get(0));
            }
            return Double.NaN;
        }
        while (values.size() > 1) {
            for (int i = 0; i < values.size(); i++) {
                int existsMaxPriority = operators.getMaxPriority(values.toArray());
                if (operators.isOperator(values.get(i).toString())
                        && operators.getPriority(values.get(i).toString()) == existsMaxPriority) {
                    double value1;
                    double value2;

                    if ("/".equals(values.get(i).toString())) {
                        String n = values.get(i + 1).toString();
                        if (n.endsWith("MM")) {
                            isDiv = true;
                            values.set(i + 1, n.substring(0, n.length() - 2));
                        }
                    }
                    value1 = parseOneValue(values, i - 1);
                    if (Double.isNaN(value1) || value1 == Double.MIN_VALUE)
                        return Double.NaN;

                    value2 = parseOneValue(values, i + 1);
                    if (Double.isNaN(value2) || value1 == Double.MIN_VALUE)
                        return Double.NaN;

                    double value = operators.calculate(values.get(i).toString(), value1, value2);
                    if (isDiv) {
                        value /= ConvertUtilCore.MM_PER_INCH;
                    }
                    if (Double.isInfinite(value))
                        return Double.NaN;
                    values.add(i + 2, value);
                    values.remove(i - 1);
                    values.remove(i - 1);
                    values.remove(i - 1);
                } else {
                    if (values.get(i) instanceof Double) {
                        if (Double.isNaN((Double) values.get(i))) {
                            return Double.NaN;
                        }
                    }
                }
            }
        }
        return (double) values.get(0);
    }

    private double parseOneValue(ArrayList<Object> values, int index) {
        double result;
        String key = values.get(index).toString();
        if (variables.isContains(key)) {
            result = ((Number) variables.getValues().get(key)).doubleValue();
        } else {
            String str = key;
            if (str.toUpperCase().contains("MM")) {
                str = str.substring(0, str.toUpperCase().indexOf("MM"));
                try {
                    result = Double.parseDouble(str);
                } catch (NumberFormatException e) {
                    result = Double.NaN;
                }
                return result / ConvertUtilCore.MM_PER_INCH;
            } else if (str.toUpperCase().contains("IN")) {
                str = str.substring(0, str.toUpperCase().indexOf("IN"));
                try {
                    result = Double.parseDouble(str);
                } catch (NumberFormatException e) {
                    result = Double.NaN;
                }
                return result;
            } else if (str.toUpperCase().contains("DEG")) {
                str = str.substring(0, str.toUpperCase().indexOf("DEG"));
                try {
                    result = Double.parseDouble(str);
                } catch (NumberFormatException e) {
                    result = Double.NaN;
                }
                return MathUtil.degreesToRadians(result);
            } else if ("TRUE".equalsIgnoreCase(str)) {
                return 1;
            } else if ("FALSE".equalsIgnoreCase(str)) {
                return 0;
            }
            try {
                result = Double.parseDouble(str);
            } catch (NumberFormatException e) {
                result = Double.NaN;
            }
        }
        return result;
    }
}
