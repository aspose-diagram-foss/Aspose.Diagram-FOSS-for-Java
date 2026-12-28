package org.aspose.diagram;

import java.util.Hashtable;

class FunctionsKeeper {
    private Hashtable functions;

    FunctionsKeeper() {
        functions = new Hashtable();
        init();
    }

    private void init() {
        this.functions.put(FormulaConst.Functions.ABS, new MyDelegate[]{ new MyDelegate(this, "ABS") });
        this.functions.put(FormulaConst.Functions.SIGN, new MyDelegate[]{ new MyDelegate(this, "SIGN") });
        this.functions.put(FormulaConst.Functions.MAX, new MyDelegate[]{ new MyDelegate(this, "MAX") });
        this.functions.put(FormulaConst.Functions.MIN, new MyDelegate[]{ new MyDelegate(this, "MIN") });
        this.functions.put(FormulaConst.Functions.SQRT, new MyDelegate[]{ new MyDelegate(this, "SQRT") });
        this.functions.put(FormulaConst.Functions.SIN, new MyDelegate[]{ new MyDelegate(this, "SIN") });
        this.functions.put(FormulaConst.Functions.COS, new MyDelegate[]{ new MyDelegate(this, "COS") });
        this.functions.put(FormulaConst.Functions.ACOS, new MyDelegate[]{ new MyDelegate(this, "ACOS") });
        this.functions.put(FormulaConst.Functions.ATAN2, new MyDelegate[]{ new MyDelegate(this, "ATAN2") });
        this.functions.put(FormulaConst.Functions.TAN, new MyDelegate[]{ new MyDelegate(this, "TAN") });
        this.functions.put(FormulaConst.Functions.IF, new MyDelegate[]{ new MyDelegate(this, "IF") });
        this.functions.put(FormulaConst.Functions.OR, new MyDelegate[]{ new MyDelegate(this, "OR") });
        this.functions.put(FormulaConst.Functions.AND, new MyDelegate[]{ new MyDelegate(this, "AND") });
        this.functions.put(FormulaConst.Functions.BITAND, new MyDelegate[]{ new MyDelegate(this, "BITAND") });
        this.functions.put(FormulaConst.Functions.NOT, new MyDelegate[]{ new MyDelegate(this, "NOT") });

        this.functions.put(FormulaConst.Functions.BOUND, new MyDelegate[]{ new MyDelegate(this, "BOUND") });

        this.functions.put(FormulaConst.Functions.STRSAME, new MyDelegate[]{ new MyDelegate(this, "STRSAME") });

        this.functions.put(FormulaConst.Functions.LOOKUP, new MyDelegate[]{ new MyDelegate(this, "LOOKUP") });

        this.functions.put(FormulaConst.Functions.INDEX, new MyDelegate[]{ new MyDelegate(this, "INDEX") });

        this.functions.put(FormulaConst.Functions.FORMAT, new MyDelegate[]{ new MyDelegate(this, "FORMAT") });
    }

    String getKnownFunction(String formula) {
        for (Object itemFunc : functions.keySet()) {
            if (formula.startsWith((String) itemFunc)) {
                return (String) itemFunc;
            }
        }
        return "";
    }

    double sTRSAME(String[] args) {
        String s1 = args[0];
        String s2 = args[1];
        if (s2.startsWith("\"")) {
            s2 = s2.substring(1);
        }
        if (s2.endsWith("\"")) {
            s2 = s2.substring(0, s2.length() - 1);
        }
        return s1.equals(s2) ? 1 : 0;
    }

    double bITAND(double[] args) {
        return ((byte) args[0] & (byte) args[1]);
    }

    double nOT(double[] args) {
        return args[0] == 1 ? 0 : 1;
    }

    double oR(double[] args) {
        return (args[0] == 1 || args[1] == 1) ? 1 : 0;
    }

    double aND(double[] args) {
        return (args[0] == 1 && args[1] == 1) ? 1 : 0;
    }

    Object iF(Object[] args) {
        if (args[1] instanceof Double) {
            return ((Double) args[0] == 1) ? (Double) args[1] : (Double) args[2];
        } else {
            return ((String) args[0]).equals("True") ? (String) args[1] : (String) args[2];
        }
    }

    double sIGN(double[] args) {
        if (args[0] > 0) {
            return 1;
        } else if (args[0] < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    double aTAN2(double[] args) {
        return Math.atan2(args[0], args[1]);
    }

    double sIN(double[] args) {
        return Math.sin(args[0]);
    }

    double cOS(double[] args) {
        return Math.cos(args[0]);
    }

    double aCOS(double[] args) {
        return Math.acos(args[0]);
    }

    double tAN(double[] args) {
        return Math.tan(args[0]);
    }

    double sQRT(double[] args) {
        return Math.sqrt(args[0]);
    }

    double aBS(double[] args) {
        return Math.abs(args[0]);
    }

    double mAX(double[] args) {
        double result = Double.NEGATIVE_INFINITY;
        for (double item : args) {
            result = Math.max(result, item);
        }
        return result;
    }

    String iNDEX(String[] args) {
        if (MiscUtils.isNumber(args[0]) && args.length == 2) {
            int index = PalFormatter.parseInt(args[0]);
            String str = args[1];
            String[] result = str.split(";");
            return result[index];
        }
        return "";
    }

    double lOOKUP(String[] args) {
        double result = Double.MAX_VALUE;
        if (args.length == 2) { // split default ";"
            String[] strs = args[1].split(";");
            for (int i = 0; i < strs.length; i++) {
                String str = strs[i];
                if (str.equals(args[0])) {
                    return i;
                }
            }
            return Double.NaN;
        } else if (args.length == 3) {
            StringBuilder regex = new StringBuilder("[");
            for (char c : args[2].toCharArray()) {
                if (!Character.isLetterOrDigit(c)) {
                    regex.append('\\');
                }
                regex.append(c);
            }
            regex.append(']');
            String[] strs = args[1].split(regex.toString());
            for (int i = 0; i < strs.length; i++) {
                String str = strs[i];
                if (str.equals(args[0])) {
                    return i;
                }
            }
            return Double.NaN;
        }
        return result;
    }

    double mIN(double[] args) {
        double result = Double.POSITIVE_INFINITY;
        for (double item : args) {
            result = Math.min(result, item);
        }
        return result;
    }

    double bOUND(double[] args) {
        if (args == null || args.length != 5) {
            return args[0];
        }

        double expr = args[0];
        double min = args[1];
        boolean fixedFlag = args[2] != 0;
        boolean ignoreNeg = args[3] != 0;
        double max = args[4];

        // If fixed is true, then expr is used as-is (no clamping)
        if (fixedFlag) {
            return expr;
        }

        // If ignoreNeg is true and expr is negative, return 0 (not relevant here usually)
        if (ignoreNeg && expr < 0) {
            return 0;
        }

        // Clamp expr to [min, max]
        if (expr < min) {
            return min;
        }
        if (expr > max) {
            return max;
        }
        return expr;
    }

    String calculateString(String key, String[] prms) {
        if (functions.containsKey(key)) {
            MyDelegate[] dg = (MyDelegate[]) functions.get(key);
            try {
                Object[] args = { prms };
                return (String) dg[0].getMethod().invoke(dg[0].getTarget(), args);
            } catch (Exception exc) {
                throw new RuntimeException(exc);
            }
        }
        return "";
    }

    double calculate(String key, String[] prms) {
        if (functions.containsKey(key)) {
            MyDelegate[] dg = (MyDelegate[]) functions.get(key);
            try {
                Object[] args = { prms };
                return (double) dg[0].getMethod().invoke(dg[0].getTarget(), args);
            } catch (Exception exc) {
                throw new RuntimeException(exc);
            }
        }
        return Double.NaN;
    }

    double calculate(String key, double[] prms) {
        if (functions.containsKey(key)) {
            MyDelegate[] dg = (MyDelegate[]) functions.get(key);
            try {
                Object[] args = { prms };
                if (key.equals("IF")) {
                    if (prms.length < 3) {
                        return Double.NaN;
                    }
                    return (prms[0] == 1) ? prms[1] : prms[2];
                }
                if (Double.isNaN(prms[0])) {
                    return Double.NaN;
                }
                return (double) dg[0].getMethod().invoke(dg[0].getTarget(), args);
            } catch (Exception exc) {
                throw new RuntimeException(exc);
            }
        }
        return Double.NaN;
    }

    double refresh(String key, String[] prms) {
        if (functions.containsKey(key)) {
            MyDelegate[] dg = (MyDelegate[]) functions.get(key);
            try {
                Object[] args = { prms };
                return (double) dg[0].getMethod().invoke(dg[0].getTarget(), args);
            } catch (Exception exc) {
                throw new RuntimeException(exc);
            }
        }
        return Double.NaN;
    }
}
