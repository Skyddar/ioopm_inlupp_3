package org.ioopm.calculator.ast;
import java.util.HashMap;

public class NamedConstant extends Atom {
    public static final HashMap<String, Double> namedConstants = new HashMap<>();

    static {
        NamedConstant.namedConstants.put("pi", Math.PI);
        NamedConstant.namedConstants.put("Pi", Math.PI);
        NamedConstant.namedConstants.put("pI", Math.PI);
        NamedConstant.namedConstants.put("PI", Math.PI);
        NamedConstant.namedConstants.put("e",  Math.E);
        NamedConstant.namedConstants.put("L", 6.022140857 * Math.pow(10, 23));
        NamedConstant.namedConstants.put("Answer", 42.0);
        NamedConstant.namedConstants.put("Ans", 42.0);        
        NamedConstant.namedConstants.put("ans", 42.0);        
    }

    @Override 
    public boolean isNamedConstant() {
        return true;
    } 

    public SymbolicExpression eval(Environment vars) {
        throw new RuntimeException("Somehow NamedCOnstant's eval method was called");
    }
}
