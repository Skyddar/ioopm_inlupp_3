package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Sin extends Unary {
    
    public Sin(SymbolicExpression primary) {
        super(primary);
    }

    public String getName() {
        return "sin";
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
            return new Constant(Math.sin(unaryArg.getValue()));
        } else {
            return new Sin(unaryArg);
        }
    }
}
