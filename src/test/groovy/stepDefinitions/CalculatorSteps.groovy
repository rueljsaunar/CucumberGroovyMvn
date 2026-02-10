package stepdefinitions

import com.example.calculator.Calculator
import io.cucumber.java.en.Given
import io.cucumber.java.en.When
import io.cucumber.java.en.Then

class CalculatorSteps {
    private static Calculator calculator
    private static int result

    @Given("I have a calculator")
    void i_have_a_calculator() {
        calculator = new Calculator()
        println("✓ Calculator initialized")
    }

    @When("I add {int} and {int}")
    void i_add_and(Integer num1, Integer num2) {
        result = calculator.add(num1, num2)
        println("✓ Adding $num1 + $num2 = $result")
    }

    @When("I subtract {int} from {int}")
    void i_subtract_from(Integer num2, Integer num1) {
        result = calculator.subtract(num1, num2)
        println("✓ Subtracting $num1 - $num2 = $result")
    }

    @When("I multiply {int} and {int}")
    void i_multiply_and(Integer num1, Integer num2) {
        result = calculator.multiply(num1, num2)
        println("✓ Multiplying $num1 * $num2 = $result")
    }

    @Then("the result should be {int}")
    void the_result_should_be(Integer expected) {
        assert result == expected : "Expected $expected but got $result"
        println("✓ Test passed: Result is $result")
    }
}