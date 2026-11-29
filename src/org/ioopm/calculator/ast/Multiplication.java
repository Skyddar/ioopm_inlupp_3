package org.ioopm.calculator.ast;

public class Multiplication extends Binary {
    //private SymbolicExpression lhs = null;
    //private SymbolicExpression rhs = null;
    
    public Multiplication(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        //this.lhs = lhs;
        //this.rhs = rhs;
    }

    
    public String getName() {
        return "*";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Multiplication) {
            return this.equals((Multiplication) other);
        } else {
            return false;
        }
    }

    public boolean equals(Addition other) {
        return this.getLHS().equals(other.getLHS()) && this.getRHS().equals(other.getRHS()); 
    }
}
