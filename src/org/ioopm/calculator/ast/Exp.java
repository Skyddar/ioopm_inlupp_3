package org.ioopm.calculator.ast;

public class Exp extends Unary {
    
    public Exp(SymbolicExpression primary) {
        super(primary);
    }

    @Override
    public String getName() {
        return "exp";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Negation) {
            return this.equals((Negation) other);
        } else {
            return false;
        }
    }

    public boolean equals(Negation other) {
        return this.toString().equals(other.toString());
    }

    @Override 
    public SymbolicExpression eval(Environment vars) {
    SymbolicExpression unaryArg = this.primary.eval(vars);
        if (unaryArg.isConstant()) {
            return new Constant(Math.exp(unaryArg.getValue()));
        } else {
            return new Exp(unaryArg);
        }
    }
}
