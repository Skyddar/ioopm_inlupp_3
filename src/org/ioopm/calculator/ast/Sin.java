package org.ioopm.calculator.ast;

public class Sin extends Unary {
    private String SIN = "sin";
    private SymbolicExpression primary = null;

    public Sin(SymbolicExpression primary) {
        super(primary);
        this.primary = primary;
    }

    public String getName() {
        return "sin";
    }
}
