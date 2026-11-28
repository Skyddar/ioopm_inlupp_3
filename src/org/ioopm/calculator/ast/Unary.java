package org.ioopm.calculator.ast;

public abstract class Unary extends SymbolicExpression {
    public SymbolicExpression primary = null;

    public Unary(SymbolicExpression primary) {
        this.primary = primary;
    }

    @Override 
    public String toString() {
        return this.getName() + " " + this.primary;
    }
}
