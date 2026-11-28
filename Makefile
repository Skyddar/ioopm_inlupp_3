all:
	javac -Xlint -d classes -sourcepath src src/org/ioopm/calculator/Calculator.java

run:
	java -cp classes org.ioopm.calculator.Calculator

play: 
	cd ./src; javac -Xlint playground.java && java -enableassertions playground

test:
	cd ./src; javac -Xlint Test.java && java -enableassertions Test

clean:
	@rm -rf classes
	@rm -f src/*.class
	@rm -f src/org/ioopm/calculator/ast/*.class

.PHONY: all  run  play  clean
