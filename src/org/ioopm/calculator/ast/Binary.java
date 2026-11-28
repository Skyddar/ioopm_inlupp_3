package org.ioopm.calculator.ast;

public abstract class Binary extends SymbolicExpression {
    private SymbolicExpression lhs = null;
    private SymbolicExpression rhs = null;

    public Binary() {

    }

    public Binary(SymbolicExpression lhs, SymbolicExpression rhs) {
        this.lhs = lhs;
        this.rhs = rhs;
    }

    /**
     * // @formatter:off
     * Method is intented to create a string representation for an expression of the Binary class
     * This is done in accordance with prescribed behaviour in inlupp3 (ctrl+f:* "examples of interaction" on inlupp3 Studium page)
     * The only diffrence between the outer-most if-else branches is that the first branch suits addition, subtraction and assignment
     * while the second branch suits multiplication and division.
     * 
     * @Retruns a String-representation of the object that this method is called upon.
     * @Example new Addition(new Constant(5),new Variable("x")) returns (5.0 + x) NOT (5.0+x)
     * @Example new Multiplication(new Constant(8),new Variable("y")) returns (8.0*x) NOT (8.0 * x)
     */
    @Override
    public String toString() {
        StringBuilder stringBuilderObject = new StringBuilder();
        if (this instanceof Addition || this instanceof Subtraction || this instanceof Assignment) {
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
            return stringBuilderObject.toString();
        }    
        else {
            // if (the priority of a subtree is lower than the priority of the current operator) {put parenthesis around the subtree}
            if (lhs.getPriority() < super.getPriority()) {
                stringBuilderObject.append("("+this.lhs+")"+this.getName());
            } 
            else {
                stringBuilderObject.append(this.lhs+this.getName());
            }
            if (rhs.getPriority() < super.getPriority()) {
                stringBuilderObject.append("("+this.rhs+")");
            } 
            else {
                stringBuilderObject.append(this.rhs);            
            }
            return stringBuilderObject.toString();
        }
        // @formatter:on
    }
}
