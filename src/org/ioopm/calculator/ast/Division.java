package org.ioopm.calculator.ast;

public class Division extends Binary {
    private SymbolicExpression lhs = null; // dividend = täljare   
    private SymbolicExpression rhs = null; // divisor  = nämnare

    public Division(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        this.lhs = lhs;
        this.rhs = rhs;
    }

    
    public String getName() {
        return "/";
    }
}
