package org.ioopm.calculator.ast;

public class Addition extends Binary {
    //private SymbolicExpression lhs = null;
    //private SymbolicExpression rhs = null;

    public Addition(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        //this.lhs = lhs;
        //this.rhs = rhs;
        priority = 50;
    }

    public String getName() {
        return "+";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Addition) {
            return this.equals((Addition) other);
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
            return new Constant(leftBinaryArg.getValue() + rightBinaryArg.getValue());
        } else {
            return new Addition(leftBinaryArg, rightBinaryArg);
        }
    }
}
