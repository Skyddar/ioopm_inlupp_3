package org.ioopm.calculator.ast;

public class Division extends Binary {
    //private SymbolicExpression lhs = null; // dividend = täljare   
    //private SymbolicExpression rhs = null; // divisor  = nämnare

    public Division(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        //this.lhs = lhs;
        //this.rhs = rhs;
    }

    
    public String getName() {
        return "/";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Division) {
            return this.equals((Division) other);
        } else {
            return false;
        }
    }

    public boolean equals(Addition other) {
        return this.getLHS().equals(other.getLHS()) && this.getRHS().equals(other.getRHS()); 
    }
    @Override
    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression leftBinaryArg = this.getLHS().eval(vars);
        SymbolicExpression rightBinaryArg = this.getRHS().eval(vars);
        if (leftBinaryArg.isConstant() && rightBinaryArg.isConstant()) {
            return new Constant(leftBinaryArg.getValue() / rightBinaryArg.getValue());
        } else {
            return new Division(leftBinaryArg, rightBinaryArg);
        }
    }
}
