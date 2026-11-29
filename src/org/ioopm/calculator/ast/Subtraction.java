package org.ioopm.calculator.ast;

public class Subtraction extends Binary {
    //private SymbolicExpression lhs = null;
    //private SymbolicExpression rhs = null;
    
    public Subtraction(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
        //this.lhs = lhs;
        //this.rhs = rhs;
        priority = 50;
    }

    public String getName() {
        return "-";
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Subtraction) {
            return this.equals((Subtraction) other);
        } else {
            return false;
        }
    }

    public boolean equals(Addition other) {
        return this.getLHS().equals(other.getLHS()) && this.getRHS().equals(other.getRHS()); 
    }
}
