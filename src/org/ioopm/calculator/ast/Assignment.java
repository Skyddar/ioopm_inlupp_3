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
    @Override
    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression leftBinaryArg = this.getLHS().eval(vars);
        Variable rightBinaryArg = (Variable) this.getRHS().eval(vars);
        vars.put(rightBinaryArg, leftBinaryArg);
        if (leftBinaryArg.isConstant()) {
            return new Constant(leftBinaryArg.getValue());
        } else {
            return leftBinaryArg;
        }
    }
    // @formatter:on
}
