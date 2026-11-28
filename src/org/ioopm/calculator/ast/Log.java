package org.ioopm.calculator.ast;

public class Log extends Unary {
    private SymbolicExpression primary = null; //QUESTION: Shouldn't this be deleted?, because Unary has a primary field and we call Unary's construcotr in Sin's constructor

    public Log(SymbolicExpression primary) {
        super(primary);
        this.primary = primary; //QUESTION: Shouldn't this be deleted?, because Unary has a primary field and we call Unary's construcotr in Sin's constructor
    }

    public String getName() {
        return "log";
    }

    public String toString() {
        return super.toString();
    }
}
