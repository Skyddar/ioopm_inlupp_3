import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.ast.SymbolicExpression.Environment;

public class Test {
	public static void testPrinting(String expected, SymbolicExpression e) {
		if (expected.equals(""+e)) {
			System.out.println("Passed: "+e);
		} else {
			System.out.println("Error: expected '"+expected+"' but got '"+e+"'");
		}
	}

    public static void testEvaluating(/*Environment vars,*/ SymbolicExpression expected, SymbolicExpression e) {
        Addition randomAddition = new Addition(new Constant(1), new Constant(2));
        Environment vars = randomAddition.new Environment();
        SymbolicExpression r = e.eval(vars);
        if (r.equals(expected)) {
            System.out.println("Passed: "+e+" and calcualted "+r);
        } else {
            System.out.println("Error: expected '"+expected+"' but got '"+e+"'"+" and calcualted "+r);
        }
    }   

	public static void main(String[] args) {
    // @formatter:off
    //-------------------------------------------------------------------------------------
        Constant randConst = new Constant(3);
        testPrinting("3.0", randConst);
    //-------------------------------------------------------------------------------------
        Cos cos3 = new Cos(new Constant(3));
        testPrinting("cos 3.0", cos3);
    //-------------------------------------------------------------------------------------
        Sin sin3 = new Sin(new Constant(3));
        testPrinting("sin 3.0", sin3);
    //-------------------------------------------------------------------------------------
        Negation neg8 = new Negation(new Constant(8));
        testPrinting("-8.0", neg8);
    //-------------------------------------------------------------------------------------
        Multiplication mul0 = new Multiplication(new Addition(new Constant(5),
                                                              new Variable("x")),
                                                 new Constant(2));
        testPrinting("(5.0 + x)*2.0", mul0);
    //-------------------------------------------------------------------------------------
        Division div1 = new Division(new Addition(new Cos(new Constant(3)),
                                                  new Constant(5)),
                                     new Constant(4));
        testPrinting("(cos 3.0 + 5.0)/4.0", div1);
    //-------------------------------------------------------------------------------------
        Addition add1 = new Addition(new Subtraction(new Sin(new Constant(3)),
                                                     new Constant(5)),
                                     new Constant(2));
        testPrinting("sin 3.0 - 5.0 + 2.0", add1);
    //-------------------------------------------------------------------------------------
        Subtraction sub1 = new Subtraction(new Subtraction(new Negation(new Constant(3)),
                                                           new Constant(5)),
                                           new Constant(2));
        testPrinting("-3.0 - 5.0 - 2.0", sub1);
    //-------------------------------------------------------------------------------------
        Multiplication mult = new Multiplication(new Constant(8),new Variable("y"));
        testPrinting("8.0*y", mult);
    //-------------------------------------------------------------------------------------
        Division div = new Division(new Constant(1),new Addition(new Constant(2), new Constant(8)));
        testPrinting("1.0/(2.0 + 8.0)", div);
    //-------------------------------------------------------------------------------------
        Assignment assign1 = new Assignment(new Subtraction(new Exp(new Constant(6)),
                                                            new Constant(48)),
                                            new Variable("!"));
        testPrinting("(exp 6.0 - 48.0) = !", assign1);
    //-------------------------------------------------------------------------------------
        Assignment assign2 = new Assignment(new Subtraction(new Log(new Constant(3)),
                                                       		new Constant(5)),
                                       		new Variable("G"));
        testPrinting("(log 3.0 - 5.0) = G", assign2);
    //-------------------------------------------------------------------------------------
        System.out.println("=============================== DIVIDER ===============================");
    //-------------------------------------------------------------------------------------
        SymbolicExpression a = new Addition(new Constant(5), new Constant(37));
        SymbolicExpression b = new Constant(42);
        testEvaluating(b, a);
    //-------------------------------------------------------------------------------------
        SymbolicExpression asd = new Variable("null");
        SymbolicExpression plainConst = new Constant(67);
        SymbolicExpression assign = new Assignment(plainConst, asd);
        testEvaluating(plainConst, assign);
    //-------------------------------------------------------------------------------------
        testEvaluating(new Constant(6), 
                       new Multiplication(new Constant(2), 
                                        new Subtraction(new Constant(5), 
                                                        new Constant(2))));
    //-------------------------------------------------------------------------------------
        testEvaluating(new Constant(0.1),
                       new Assignment(new Division(new Constant(1),
                                                   new Addition(new Constant(2), 
                                                                new Constant(8))),
                                      new Variable("a")));    
    //-------------------------------------------------------------------------------------
        testEvaluating(new Constant(-0.8935409432921488),
                       new Negation(new Sin(new Exp(new Constant(0.1)))));
                       
    //-------------------------------------------------------------------------------------
        SymbolicExpression c1 = new Constant(3);
        SymbolicExpression a1 = new Assignment(new Constant(67), new Variable("x"));
        System.out.println(a1);
        testEvaluating(new Constant(70), 
                       new Assignment(new Addition(c1, a1),
                                      new Variable("y")));
    //-------------------------------------------------------------------------------------
        testEvaluating(/*new Negation*/(new Constant(-5)), 
                       new Assignment(new Negation(new Negation(new Negation(new Constant(5)))),
                                      new Variable("x")));
    //------------------------------------------------------------------------------------- 
        SymbolicExpression aa = new Variable("a");
        SymbolicExpression bb = aa;
        SymbolicExpression cc = new Variable("a");
        System.out.println("aa = " + aa.hashCode() + "\nbb = " + bb.hashCode() + "\ncc = " + cc.hashCode());
    //-------------------------------------------------------------------------------------
    // @formatter:on
	}
}
