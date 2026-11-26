package org.ioopm.calculator.ast;

public class Division extends Binary {
    private char DIVISION = '/';
    private SymbolicExpression lhs = null;
    private SymbolicExpression rhs = null;

    public Division(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        this.lhs = lhs;
        this.rhs = rhs;
    }

    public String getName() {
        return "/";
    }
}
