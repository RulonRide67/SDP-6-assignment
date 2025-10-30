import Context.*;
import ConcreteStrategy.*;
import Strategy.Strategy;

public class Main {
    public static void main(String[] args) {
        Strategy add = new ConcreteStrategyAdd();
        Strategy sub = new ConcreteStrategySubtract();
        Strategy mul = new ConcreteStrategyMultiply();

        Context context = new Context(null);
        int a = 10, b=5;

        context.setStrategy(add);
        System.out.println("Add: " + context.executeStrategy(a, b));

        context.setStrategy(sub);
        System.out.println("Subtract: " + context.executeStrategy(a, b));

        context.setStrategy(mul);
        System.out.println("Multiply: " + context.executeStrategy(a, b));
    }
}
