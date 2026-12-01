package org.ioopm.calculator.ast;
import java.util.HashMap;
public class Assignment extends Binary {
    // private SymbolicExpression lhs = null;
    // private SymbolicExpression rhs = null;

    public Assignment(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        // this.lhs = lhs;
        // this.rhs = rhs;
    }

    public SymbolicExpression getLHS() {
        return super.getLHS();
    }

    public SymbolicExpression getRHS() {
        return super.getRHS();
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

    public boolean equals(Addition other) {
        return this.getLHS().equals(other.getLHS()) && this.getRHS().equals(other.getRHS());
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
