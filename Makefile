all:
	javac -d classes -sourcepath src src/org/ioopm/calculator/Calculator.java

run:
	java -cp classes org.ioopm.calculator.Calculator

test:
	cd ./src; javac Test.java && java -enableassertions Test

clean:
	rm -rf classes
	rm -f src/*.class
	rm -f src/org/ioopm/calculator/ast/*.class

.PHONY: all clean run
