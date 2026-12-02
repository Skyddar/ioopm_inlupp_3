package org.ioopm.calculator.ast;

public abstract class Command extends SymbolicExpression {
    //private String QUIT = "Quit";
    //private String VARS = "Vars";    

    public SymbolicExpression eval(Environment vars) {
        throw new RuntimeException("ERROR: Commands may not be evaluated!");
    }

    @Override 
    public boolean isCommand() {
        return true;
    }
    
}
