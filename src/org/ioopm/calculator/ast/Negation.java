package org.ioopm.calculator.ast;

public class Negation extends Unary {
    private String NEG = "Neg";
    private char NEGATION = '-';
    private SymbolicExpression primary = null;

    public Negation(SymbolicExpression primary) {
        super(primary);
        this.primary = primary;
    }

    public String getName() {
        return "neg";
    }
}
