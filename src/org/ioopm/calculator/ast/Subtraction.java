package org.ioopm.calculator.ast;

public class Subtraction extends Binary {
    private char SUBTRACTION = '-';
    private SymbolicExpression lhs = null;
    private SymbolicExpression rhs = null;
    
    public Subtraction(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        this.lhs = lhs;
        this.rhs = rhs;
        priority = 50;
    }

    public String getName() {
        return "-";
    }
}
