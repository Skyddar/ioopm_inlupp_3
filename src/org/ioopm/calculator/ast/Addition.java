package org.ioopm.calculator.ast;

public class Addition extends Binary {
    private char ADDITION = '+';
    private SymbolicExpression lhs = null;
    private SymbolicExpression rhs = null;

    public Addition(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        this.lhs = lhs;
        this.rhs = rhs;
        priority = 50;
    }

    public String getName() {
        return "+";
    }
}
