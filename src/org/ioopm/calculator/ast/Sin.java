package org.ioopm.calculator.ast;

public class Sin extends Unary {
    private SymbolicExpression primary = null; //QUESTION: Shouldn't this be deleted?, because Unary has a primary field and we call Unary's construcotr in Sin's constructor
    
    public Sin(SymbolicExpression primary) {
        super(primary);
        this.primary = primary; //QUESTION: Shouldn't this be deleted?, because Unary has a primary field and we call Unary's construcotr in Sin's constructor
    }

    public String getName() {
        return "sin";
    }

    //public String toString() {
    //return super.toString();
    //}
}
