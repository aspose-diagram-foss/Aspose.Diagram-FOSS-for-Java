package org.aspose.diagram;

import java.util.Hashtable;

/**
 * Keeps records with mathematics operators and correspond them to needed method of calculation.
 */
class OperatorsKeeper {
    private Hashtable operators;

    OperatorsKeeper() {
        operators = new Hashtable();
        init();
    }

    /**
     * Determines whether the collection contains a specific operator.
     *
     * @param key the operator key
     * @return true if the operator exists, false otherwise
     */
    boolean isOperator(String key) {
        return operators.containsKey(key);
    }

    /**
     * Get max priority of operators in the array.
     *
     * @param operatorNames array of operator names
     * @return the maximum priority found
     */
    int getMaxPriority(Object[] operatorNames) {
        int result = 0;
        for (Object item : operatorNames) {
            int priority = this.getPriority(item.toString());
            if (priority > result) {
                result = priority;
            }
        }
        return result;
    }

    /**
     * Get priority of operator.
     *
     * @param operatorName the operator name
     * @return priority value
     */
    int getPriority(String operatorName) {
        if ((operatorName.equals("^")) || (operatorName.equals(">"))) {
            return 3;
        } else if (operatorName.equals("*") || operatorName.equals("/")) {
            return 2;
        } else if (operatorName.equals("+") || operatorName.equals("-")) {
            return 1;
        } else {
            return 0;
        }
    }

    /**
     * Calculate mathematic result for specified operator and 2 values.
     *
     * @param key    the operator key
     * @param value1 first operand
     * @param value2 second operand
     * @return calculation result or Double.NaN if operator not found
     */
    double calculate(String key, double value1, double value2) {
        if (operators.containsKey(key)) {
            MyDelegate[] dg = (MyDelegate[]) operators.get(key);
            try {
                Object[] args = {value1, value2};
                return (double) dg[0].getMethod().invoke(dg[0].getTarget(), args);
            } catch (Exception exc) {
                throw new RuntimeException(exc);
            }
        }
        return Double.NaN;
    }

    private void init() {
        this.operators.put(FormulaConst.Operators.MULTIPLY, new MyDelegate[]{new MyDelegate(this, "Multiply")});
        this.operators.put(FormulaConst.Operators.ADD, new MyDelegate[]{new MyDelegate(this, "Add")});
        this.operators.put(FormulaConst.Operators.DIVIDE, new MyDelegate[]{new MyDelegate(this, "Divide")});
        this.operators.put(FormulaConst.Operators.SUBTRACT, new MyDelegate[]{new MyDelegate(this, "Subtract")});
        this.operators.put(FormulaConst.Operators.LARGER_THAN, new MyDelegate[]{new MyDelegate(this, "LargerThan")});
        this.operators.put(FormulaConst.Operators.LESS_THAN, new MyDelegate[]{new MyDelegate(this, "LessThan")});
        this.operators.put(FormulaConst.Operators.POW, new MyDelegate[]{new MyDelegate(this, "Pow")});
        this.operators.put(FormulaConst.Operators.EQUAL, new MyDelegate[]{new MyDelegate(this, "Equal")});
    }

    double pow(double value1, double value2) {
        return Math.pow(value1, value2);
    }

    double multiply(double value1, double value2) {
        return value1 * value2;
    }

    double add(double value1, double value2) {
        return value1 + value2;
    }

    double divide(double value1, double value2) {
        return value1 / value2;
    }

    double subtract(double value1, double value2) {
        return value1 - value2;
    }

    double largerThan(double value1, double value2) {
        return value1 > value2 ? 1.0 : 0.0;
    }

    double lessThan(double value1, double value2) {
        return value1 < value2 ? 1.0 : 0.0;
    }

    double equal(double value1, double value2) {
        return value1 == value2 ? 1.0 : 0.0;
    }
}
