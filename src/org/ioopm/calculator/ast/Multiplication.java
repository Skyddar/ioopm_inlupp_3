package org.ioopm.calculator.ast;

public class Multiplication extends Binary {

    public Multiplication(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
    }
    
    public String getName() {
        return "*";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Multiplication) {
            return this.equals((Multiplication) other);
        } else {
            return false;
        }
    }

    public boolean equals(Multiplication other) {
        return this.getLHS().equals(other.getLHS()) && this.getRHS().equals(other.getRHS()); 
    }
    
    @Override
    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression leftBinaryArg = this.getLHS().eval(vars);
        SymbolicExpression rightBinaryArg = this.getRHS().eval(vars);
        if (leftBinaryArg.isConstant() && rightBinaryArg.isConstant()) {
            return new Constant(leftBinaryArg.getValue() * rightBinaryArg.getValue());
        } else {
            return new Multiplication(leftBinaryArg, rightBinaryArg);
        }
    }
}
