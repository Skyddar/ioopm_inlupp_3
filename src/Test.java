import org.ioopm.calculator.ast.*;

public class Test {
    public static void testPrinting(String expected, SymbolicExpression e) {
        assert expected.equals(("" + e)) : ("Error: expected '" + expected + "' but got '" + e + "'");
        if (expected.equals("" + e)) {
            System.out.println("Passed: " + e);
        } else {
            System.out.println("Error: expected '" + expected + "' but got '" + e + "'");
        }
    }
    public static void main(String[] args) {
        Constant c1 = new Constant(5);
        testPrinting("5", c1);
        Constant c2 = new Constant(2);
        Variable v = new Variable("x");
        testPrinting("x", v);
        Addition a = new Addition(c1, v);
        testPrinting("5 + x", a);
        Multiplication m = new Multiplication(a, c2);

        testPrinting("(5 + x) * 2", m);
    }
}
