package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Constants extends Atom {
    public static final HashMap<String, Double> namedConstants = new HashMap<>();

    public Constants(String whatever, Double owowo) {
        // TODO: 
    }

    static {
        Constants.namedConstants.put("pi", Math.PI);
        Constants.namedConstants.put("Pi", Math.PI);
        Constants.namedConstants.put("pI", Math.PI);
        Constants.namedConstants.put("PI", Math.PI);
        Constants.namedConstants.put("e",  Math.E);
        Constants.namedConstants.put("L", 6.022140857 * Math.pow(10, 23));
        Constants.namedConstants.put("Answer", 42.0);
        Constants.namedConstants.put("Ans", 42.0);        
        Constants.namedConstants.put("ans", 42.0);        
    }

    @Override 
    public boolean isNamedConstant() {
        return true;
    } 

    public SymbolicExpression eval(Environment vars) {
        throw new RuntimeException("Somehow NamedCOnstant's eval method was called");
    }
}
