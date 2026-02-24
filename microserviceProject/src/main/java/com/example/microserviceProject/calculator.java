package com.example.microserviceProject;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/math")


public class calculator {
    @GetMapping("/")

public String healthCheck() {
    return "Math Microservice is running";
}
    @PostMapping("/add")
    public Result add(@RequestBody Operation op) {
        return new Result(op.getA() + op.getB());
    }
    @PostMapping("/subtract")
    public Result subtract(@RequestBody Operation op) {
        return new Result(op.getA() - op.getB());
    }
    @PostMapping("/multiply")
    public Result multiply(@RequestBody Operation op) {
        return new Result(op.getA() * op.getB());
    }
    @PostMapping("/divide")
    public Result divide(@RequestBody Operation op) {
        if (op.getB() == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return new Result(op.getA() / op.getB());
    }
    static class Operation {
        private double a;
        private double b;
        public double getA() { return a; }
        public void setA(double a) { this.a = a; }
        public double getB() { return b; }
        public void setB(double b) { this.b = b; }
    }
    static class Result {
        private double result;
        public Result(double result) { this.result = result; }
        public double getResult() { return result; }
        public void setResult(double result) { this.result = result; }
    }
}
