package org.ioopm.calculator.ast;

public class Subtraction extends Binary {
    private SymbolicExpression lhs = null;
    private SymbolicExpression rhs = null;
    
    public Subtraction(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        this.lhs = lhs;
        this.rhs = rhs;
        priority = 50;
    }

    public String getName() {
        return "-";
    }
    
    /**
     * Method is intented to create a string representation for an expression of the Addition and Subtraction Class.
     * Method favours addition and subtraction, by virtue of extra space-characters. (in accordance with prescribed behaviour in inlupp3 ctrl+f: "examples of interaction")
     * @Retruns a String
     * @Example new Addition(new Constant(5),new Variable("x")) returns (5.0 + x) NOT (5.0+x) 
    */
    public String toString() {
        StringBuilder stringBuilderObject = new StringBuilder();
        // @formatter:off
        // if (the priority of a subtree is lower than the priority of the current operator) {put parenthesis around the subtree}
        if (lhs.getPriority() < super.getPriority()) {
            stringBuilderObject.append("("+this.lhs+") "+this.getName());
        } 
        else {
            stringBuilderObject.append(this.lhs+" "+this.getName());
        }
        if (rhs.getPriority() < super.getPriority()) {
            stringBuilderObject.append(" ("+this.rhs+")");
        } 
        else {
            stringBuilderObject.append(" "+this.rhs);            
        }
        // @formatter:on
        return (String.valueOf(stringBuilderObject));
        // return this.lhs + this.getName() + "" + this.rhs;
    }
}
