package org.ioopm.calculator.ast;

import java.util.HashMap;

//import java.io.StreamCorruptedException;

//import javax.management.RuntimeErrorException;

public abstract class SymbolicExpression {
    private String name;
    private String[] subExpressions;
    protected int priority = 100;
    /// The second argument allows us to pass in 0 or more arguments
    public SymbolicExpression(String name, Object... subExpressions) {
        this.name = name;
        this.subExpressions = new String[subExpressions.length];
        for (int i = 0; i < subExpressions.length; ++i) {
            this.subExpressions[i] = subExpressions[i].toString();
        }
    }

    /// Temporary constructor to make compilation possible
    public SymbolicExpression() {

    }

    public class Environment extends HashMap<Variable, SymbolicExpression> {}

    /// Returns e.g., "Constant(42)" if name is "Constant" and subExpressions is ["42"]
    public String toString(String msg) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append("(");
        for (int i = 1; i < this.subExpressions.length; ++i) {
            sb.append(this.subExpressions[i]);
            if (i + 1 < subExpressions.length) {
                sb.append(", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean isConstant() {
        return false;
    }

    public String getName() {
        throw new RuntimeException("getName() can only be called on expression with operator");
    }

    public int getPriority() {
        return this.priority;
    }

    public double getValue() {
        throw new RuntimeException("getValue() can only be called on Constant objects");
    }

    public abstract SymbolicExpression eval(Environment vars);

    public boolean isCommand() {
        return false;
    }

}
