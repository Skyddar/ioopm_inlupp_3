package org.ioopm.calculator.ast;

public class Multiplication extends Binary {
    private char MULTIPLICATION = '*';
    private SymbolicExpression lhs = null;
    private SymbolicExpression rhs = null;
    
    public Multiplication(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        this.lhs = lhs;
        this.rhs = rhs;
    }

    public String getName() {
        return "*";
    }
}
