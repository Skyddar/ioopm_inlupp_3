package org.ioopm.calculator.ast;

public class Log extends Unary {
    private String LOG = "Log";
    private SymbolicExpression primary = null;

    
    public Log(SymbolicExpression primary) {
        super(primary);
        this.primary = primary;
    }

    public String getName() {
        return "log";
    }
}
