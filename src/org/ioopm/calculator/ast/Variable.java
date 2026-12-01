package org.ioopm.calculator.ast;

public class Variable extends Atom {
    private String identifier;

    public Variable(String identifier) {
        this.identifier = identifier;
    }

    @Override 
    public String toString() {
        return this.identifier;
    }

    @Override 
    public boolean equals(Object other) {
        if (other instanceof Variable) {
            return this.equals((Variable) other);
        } else {
            return false;
        }
    }

    public boolean equals(Variable other) {
        /// access a private field of other!
        return this.identifier == other.identifier;
    }

    @Override 
    public SymbolicExpression eval(Environment vars){
        if (vars.containsKey((Object)this.identifier)) {
            return vars.get((Object)this.identifier);
        }
        return new Variable(this.identifier);
    }

    public int hashCode() {
        return this.identifier.hashCode();
    }
}
