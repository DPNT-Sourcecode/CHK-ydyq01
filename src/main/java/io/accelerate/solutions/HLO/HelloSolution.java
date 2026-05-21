package io.accelerate.solutions.HLO;

public class HelloSolution {
    public String hello(String friendName) {
        if (friendName == null || friendName.isBlank())
            return "Hello, World!";

        return String.format("Hello, %s!", friendName);
    }
}


