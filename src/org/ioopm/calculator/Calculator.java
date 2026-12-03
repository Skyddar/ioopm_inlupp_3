package org.ioopm.calculator;

import java.io.IOException;
import java.io.StreamTokenizer;



import java.util.logging.ConsoleHandler;

import org.ioopm.calculator.parser.*;
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.ast.SymbolicExpression.Environment;

public class Calculator {
    private final static Addition randomAddition = new Addition(new Constant(1), new Constant(2));
    private final static Environment vars = randomAddition.new Environment();
    private final static StreamTokenizer strmtknzer = new StreamTokenizer(System.in);
    
    private final static CalculatorParser prser = new CalculatorParser(strmtknzer, vars);
    //SymbolicExpression parseResult = this.prser.parse(, );

    public static void main(String[] args) {
        /**
         * we want to obtain a handle to a console object from which we can:
         * read strings,
         * create a parser,
         * create an empty hashmap of variables,
         * and then go into the event loop.
         */

        
        
        boolean keepGoingIsTrue = true;
        while (keepGoingIsTrue) {
            String input = System.console().readLine();
            SymbolicExpression parseResult;
            try {
                parseResult = prser.parse(input, vars);
            } catch (IOException e) {
                System.err.println(e);
            }
            if (parseResult.isCommand()) {
                parseResult.co
            }

        }
    }
}
