package org.ioopm.calculator.ast;

public class Assignment extends Binary {
   
    public Assignment(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
    }

    public String getName() {
        return "=";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Assignment) {
            return this.equals((Assignment) other);
        } else {
            return false;
        }
    }

    public boolean equals(Assignment other) {
        return super.getLHS().equals(other.getLHS()) && super.getRHS().equals(other.getRHS());
    }


    // @formatter:off
    public class IllegalAssignmentException extends RuntimeException {}
    @Override
    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression leftBinaryArg = this.getLHS().eval(vars);
        SymbolicExpression rightBinaryArg = this.getRHS().eval(vars);
        if (rightBinaryArg.isNamedConstant()) {
            throw new IllegalAssignmentException();
        }
 
        vars.put((Variable) rightBinaryArg, leftBinaryArg);
        if (leftBinaryArg.isConstant()) {
            return new Constant(leftBinaryArg.getValue());
        } else {
            return leftBinaryArg;
        }
    }
    // @formatter:on
}
