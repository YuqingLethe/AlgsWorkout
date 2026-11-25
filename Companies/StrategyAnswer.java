package Companies;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BinaryOperator;

/**
 * StrategyPractice.java 的参考答案。题目描述在 StrategyPractice.java 里。
 */
public class StrategyAnswer {

    static class Problem1 {
        interface DiscountStrategy {
            double apply(double price);
        }

        static class NoDiscount implements DiscountStrategy {
            @Override
            public double apply(double price) {
                return price;
            }
        }

        static class PercentOff implements DiscountStrategy {
            private final double percent;

            PercentOff(double percent) {
                if (percent < 0 || percent > 100) {
                    throw new IllegalArgumentException("Invalid discount");
                }
                this.percent = percent;
            }

            @Override
            public double apply(double price) {
                return price * (1 - percent / 100);
            }
        }

        static class FixedOff implements DiscountStrategy {
            private final double amount;

            FixedOff(double amount) {
                if (amount < 0) {
                    throw new IllegalArgumentException("Invalid discount");
                }
                this.amount = amount;
            }

            @Override
            public double apply(double price) {
                return Math.max(0, price - amount);
            }
        }

        /** Context：只依赖接口，不关心具体是哪种折扣 */
        static class Checkout {
            private DiscountStrategy strategy = new NoDiscount();

            void setStrategy(DiscountStrategy strategy) {
                this.strategy = strategy == null ? new NoDiscount() : strategy;
            }

            double total(double price) {
                return strategy.apply(price);
            }
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            Checkout checkout = new Checkout();
            while (n-- > 0) {
                String[] p = in.nextLine().split(" ");
                double price = Double.parseDouble(p[0]);
                try {
                    switch (p[1]) {
                        case "percent":
                            checkout.setStrategy(new PercentOff(Double.parseDouble(p[2])));
                            break;
                        case "fixed":
                            checkout.setStrategy(new FixedOff(Double.parseDouble(p[2])));
                            break;
                        default:
                            checkout.setStrategy(new NoDiscount());
                            break;
                    }
                    System.out.println(String.format(Locale.US, "%.2f", checkout.total(price)));
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    static class Problem2 {
        static class Calculator {
            private final Map<String, BinaryOperator<Integer>> ops = new HashMap<>();

            Calculator() {
                register("add", (a, b) -> a + b);
                register("sub", (a, b) -> a - b);
                register("mul", (a, b) -> a * b);
                register("div", (a, b) -> a / b); // b == 0 时自动抛 ArithmeticException
            }

            void register(String op, BinaryOperator<Integer> fn) {
                ops.put(op, fn);
            }

            int calculate(String op, int a, int b) {
                BinaryOperator<Integer> fn = ops.get(op);
                if (fn == null) {
                    throw new UnsupportedOperationException("Unknown operation: " + op);
                }
                return fn.apply(a, b);
            }
        }

        public static void main(String[] args) {
            Calculator calc = new Calculator();
            calc.register("mod", (a, b) -> a % b);

            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                String[] p = in.nextLine().split(" ");
                try {
                    System.out.println(calc.calculate(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2])));
                } catch (ArithmeticException e) {
                    System.out.println("Error: division by zero");
                } catch (UnsupportedOperationException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}
