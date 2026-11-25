package Companies;

import java.util.Locale;
import java.util.Scanner;
import java.util.function.BinaryOperator;

/**
 * Strategy 模式练习（2 题）。参考答案见 StrategyAnswer.java，先自己写！
 *
 * 运行：
 *   javac -d /tmp/out Companies/StrategyPractice.java
 *   java -cp /tmp/out 'Companies.StrategyPractice$Problem1'
 *   java -cp /tmp/out 'Companies.StrategyPractice$Problem2'
 */
public class StrategyPractice {

    /*
     * ===================== Problem 1：折扣策略 =====================
     * 实现三种折扣策略和 Checkout（上下文类）：
     *   NoDiscount            原价
     *   PercentOff(percent)   打折，百分比必须在 [0, 100]，否则构造时抛 IllegalArgumentException("Invalid discount")
     *   FixedOff(amount)      立减，amount 不能为负（同样抛 "Invalid discount"），结果最低为 0，不能出现负价格
     *   Checkout              setStrategy(DiscountStrategy)；total(price) 返回折后价
     *                         没设置策略（或设置 null）时按原价
     *
     * 样例输入（每行 "价格 类型 [参数]"）：
     *   4
     *   100 none
     *   100 percent 10
     *   5 fixed 10
     *   80 percent 150
     * 样例输出：
     *   100.00
     *   90.00
     *   0.00
     *   Invalid discount
     */
    static class Problem1 {
        /** 题目给的 */
        interface DiscountStrategy {
            double apply(double price);
        }

        /** 从这里开始写（NoDiscount、PercentOff、FixedOff、Checkout） */
        static class NoDiscount implements DiscountStrategy {
            public double apply(double price) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        static class PercentOff implements DiscountStrategy {
            PercentOff(double percent) {
            }

            public double apply(double price) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        static class FixedOff implements DiscountStrategy {
            FixedOff(double amount) {
            }

            public double apply(double price) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        static class Checkout {
            void setStrategy(DiscountStrategy strategy) {
            }

            double total(double price) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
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

    /*
     * ===================== Problem 2：Lambda 版 Strategy（计算器）=====================
     * 实现 Calculator，每个运算就是一个策略（BinaryOperator<Integer>）：
     *   构造时预先注册 add / sub / mul / div
     *   register(op, fn)         注册（或覆盖）一个运算
     *   calculate(op, a, b)      执行；op 不存在抛 UnsupportedOperationException("Unknown operation: <op>")
     *
     * 要求：
     *   1. 不能写 switch / if-else 判断 op，用 Map<String, BinaryOperator<Integer>>
     *   2. div 除以 0 时不要自己处理，让 ArithmeticException 抛出去（main 里会捕获）
     *
     * 样例输入（每行 "op a b"）：
     *   5
     *   add 3 4
     *   div 8 2
     *   div 1 0
     *   mod 7 3
     *   pow 2 3
     * 样例输出：
     *   7
     *   4
     *   Error: division by zero
     *   1
     *   Unknown operation: pow
     */
    static class Problem2 {
        /** 从这里开始写 */
        static class Calculator {
            void register(String op, BinaryOperator<Integer> fn) {
                throw new UnsupportedOperationException("TODO");
            }

            int calculate(String op, int a, int b) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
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
