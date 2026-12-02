package org.ioopm.calculator.ast;

public class Negation extends Unary {

    public Negation(SymbolicExpression primary) {
        super(primary);
    }

    @Override
    public String getName() {
        return "-";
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
            return new Constant(-1 * (unaryArg.getValue()));
        } else {
            return new Negation(unaryArg);
        }
    }

    @Override 
    public String toString() {
        return this.getName()+this.primary;
    }
}
