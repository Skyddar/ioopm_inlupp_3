all:
	javac -d classes -sourcepath src src/org/ioopm/calculator/Calculator.java

run:
	java -cp classes org.ioopm.calculator.Calculator

test:
	cd ./src; javac Test.java && java -enableassertions Test

clean:
	rm -rf classes

.PHONY: all clean run