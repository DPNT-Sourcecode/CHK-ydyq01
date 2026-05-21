package io.accelerate.solutions.HLO;

import io.accelerate.runner.SolutionNotImplementedException;

public class HelloSolution {
    public String hello(String friendName) {
        if (friendName.isBlank()) {
            return "Hello World!";
        }

        return String.format("Hello World, %s!", friendName);
    }
}



