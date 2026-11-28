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
        Constant randConst = new Constant(3);
        testPrinting("3.0", randConst);
        //-------------------------------------------------------------------------------------
        Cos cos3 = new Cos(new Constant(3));
        testPrinting("cos 3.0", cos3);  // We should expect cos(3 rad) = -0.9899924966 when we have implemented 'mathematical evaluation' with Math.cos
        //-------------------------------------------------------------------------------------
        Sin sin3 = new Sin(new Constant(3));
        testPrinting("sin 3.0", sin3);  // We should expect sin(3 rad) = 0.14112000806 when we have implemented 'mathematical evaluation' with Math.sin
        //-------------------------------------------------------------------------------------
        Negation neg8 = new Negation(new Constant(8));
        testPrinting("- 8.0", neg8);
        //-------------------------------------------------------------------------------------
        Multiplication mul0 = new Multiplication(new Addition(new Constant(5),
                                                              new Variable("x")),
                                                 new Constant(2));
        testPrinting("(5.0 + x)*2.0", mul0);
            //-------------------------------------------------------------------------------------
        Division div1 = new Division(new Addition(new Cos(new Constant(3)),
                                                  new Constant(5)),
                                     new Constant(4));
        testPrinting("(cos(3.0) + 5)/4.0", div1);
        //-------------------------------------------------------------------------------------
        Addition add1 = new Addition(new Subtraction(new Sin(new Constant(3)),
                                                     new Constant(5)),
                                     new Constant(2));
        testPrinting("(sin(3) + 5)*2", add1);
        //-------------------------------------------------------------------------------------
        Subtraction sub1 = new Subtraction(new Subtraction(new Negation(new Constant(3)),
                                                           new Constant(5)),
                                           new Constant(2));
        testPrinting("(-(3) - 5) - 2", sub1);
        //-------------------------------------------------------------------------------------
        Assignment assign1 = new Assignment(new Subtraction(new Exp(new Constant(3)),
                                                            new Constant(5)),
                                            new Variable("!"));
        testPrinting("Exp(6) - 48 = G", assign1);
        //-------------------------------------------------------------------------------------
        Assignment assign2 = new Assignment(new Subtraction(new Log(new Constant(3)),
                                                       		new Constant(5)),
                                       		new Variable("G"));
        testPrinting(" Log(3) - 5 = G", assign2);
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
