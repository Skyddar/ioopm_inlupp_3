package org.ioopm.calculator.ast;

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
}
