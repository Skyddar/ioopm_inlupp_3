package org.ioopm.calculator.ast;

public class Subtraction extends Binary {
    
    public Subtraction(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        priority = 50;
    }

    public String getName() {
        return "-";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Subtraction) {
            return this.equals((Subtraction) other);
        } else {
            return false;
        }
    }

    public boolean equals(Subtraction other) {
        return this.getLHS().equals(other.getLHS()) && this.getRHS().equals(other.getRHS()); 
    }

    @Override
    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression leftBinaryArg = this.getLHS().eval(vars);
        SymbolicExpression rightBinaryArg = this.getRHS().eval(vars);
        if (leftBinaryArg.isConstant() && rightBinaryArg.isConstant()) {
            return new Constant(leftBinaryArg.getValue() - rightBinaryArg.getValue());
        } else {
            return new Subtraction(leftBinaryArg, rightBinaryArg);
        }
    }
}
