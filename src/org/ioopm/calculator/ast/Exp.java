package org.ioopm.calculator.ast;

public class Exp extends Unary {
    
    public Exp(SymbolicExpression primary) {
        super(primary);
    }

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
}
