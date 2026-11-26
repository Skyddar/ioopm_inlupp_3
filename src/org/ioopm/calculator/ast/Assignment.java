package org.ioopm.calculator.ast;

public class Assignment extends Binary {
    private char ASSIGNMENT = '=';
    private SymbolicExpression lhs = null;
    private SymbolicExpression rhs = null;
    
    public Assignment(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        this.lhs = lhs;
        this.rhs = rhs;
    }

    public String getName() {
        return "=";
    }
}
