package stepdefinitions

import com.example.calculator.Calculator

this.metaClass.mixin(cucumber.api.groovy.EN)

def calculator
def result

Given(~'^I have a calculator$') { ->
    calculator = new Calculator()
    println("Calculator initialized")
}

When(~'^I add (\\d+) and (\\d+)$') { int num1, int num2 ->
    result = calculator.add(num1, num2)
    println("Adding $num1 + $num2 = $result")
}

When(~'^I subtract (\\d+) from (\\d+)$') { int num2, int num1 ->
    result = calculator.subtract(num1, num2)
    println("Subtracting $num1 - $num2 = $result")
}

When(~'^I multiply (\\d+) and (\\d+)$') { int num1, int num2 ->
    result = calculator.multiply(num1, num2)
    println("Multiplying $num1 * $num2 = $result")
}

Then(~'^the result should be (\\d+)$') { int expected ->
    assert result == expected : "Expected $expected but got $result"
    println("✓ Test passed: Result is $result")
}