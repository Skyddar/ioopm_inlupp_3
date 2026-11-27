import org.ioopm.calculator.ast.*;

public class Test {
	public static void testPrinting(String expected, SymbolicExpression e) {
		if (expected.equals("" + e)) {
			System.out.println("Passed: " + e);
		} else {
			System.out.println("Error: expected '" + expected + "' but got '" + e + "'");
		}
	}

	public static void main(String[] args) {
		// @formatter:off
//-------------------------------------------------------------------------------------
        Multiplication mul0 = new Multiplication(new Addition(new Constant(5), 
                                                              new Variable("x")), 
                                                 new Constant(2));
        testPrinting("(5 + x) * 2 ==> ", mul0);     
//-------------------------------------------------------------------------------------
        Division div1 = new Division(new Addition(new Cos(new Constant(3)), 
                                                  new Constant(5)), 
                                     new Constant(4));
        testPrinting("(cos(3) + 5) / 4 ==> ", div1);
//-------------------------------------------------------------------------------------
        Addition add1 = new Addition(new Subtraction(new Sin(new Constant(3)), 
                                                     new Constant(5)), 
                                     new Constant(2));
        testPrinting("(sin(3) + 5) * 2 ==> ", add1);
//-------------------------------------------------------------------------------------
        Subtraction sub1 = new Subtraction(new Subtraction(new Negation(new Constant(3)), 
                                                           new Constant(5)), 
                                           new Constant(2));
        testPrinting("(-(3) - 5) - 2 ==> ", sub1);
//-------------------------------------------------------------------------------------
        Assignment assign1 = new Assignment(new Subtraction(new Exp(new Constant(3)), 
                                                            new Constant(5)), 
                                            new Variable("!"));
        testPrinting("Exp(6) - 48 = G  ==> ", assign1);
//-------------------------------------------------------------------------------------
        Assignment assign2 = new Assignment(new Subtraction(new Log(new Constant(3)), 
                                                       		new Constant(5)), 
                                       		new Variable("G"));
        testPrinting(" Log(3) - 5 = G  ==> ", assign2);
//-------------------------------------------------------------------------------------

/**
 *  3**5 ++ x [Failure handling -- no crashing.]
 *  *** Syntax Error: Unexpected: *
 *  
 *  1/0 [Some errors can be left to Java to handle.]
 * 	Infinity
 * 	
 *  a + b [Sometimes evaluation results in an expression]
 *  1.0 + b
 * 
 * 	testing of ans
 * */
        // @formatter:on
	}
}
