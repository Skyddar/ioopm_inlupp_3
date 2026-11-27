package org.ioopm.calculator.ast;

public class Cos extends Unary {
    private String COS = "Cos";
    private SymbolicExpression primary = null;


    public Cos(SymbolicExpression primary) {
        super(primary);
        this.primary = primary;
    }

    public String getName() {
        return "cos";
    }
}
