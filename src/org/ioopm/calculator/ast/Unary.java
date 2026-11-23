package org.ioopm.calculator.ast;

public abstract class Unary extends SymbolicExpression {
    private SymbolicExpression primary = null;

    public Unary() {

    }

    public Unary(SymbolicExpression primary) {
        this.primary = primary;
    }
}
