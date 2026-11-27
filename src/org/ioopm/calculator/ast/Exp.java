package org.ioopm.calculator.ast;

public class Exp extends Unary {
    private String EXP = "Exp";
    private SymbolicExpression primary = null;


    public Exp(SymbolicExpression primary) {
        super(primary);
        this.primary = primary;
    }

    public String getName() {
        return "exp";
    }
}
