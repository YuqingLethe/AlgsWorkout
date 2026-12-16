package Companies;

import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Factory 模式练习（2 题）。参考答案见 FactoryAnswer.java，先自己写！
 *
 * 运行：
 *   javac -d /tmp/out Companies/FactoryPractice.java
 *   java -cp /tmp/out 'Companies.FactoryPractice$Problem1'
 *   java -cp /tmp/out 'Companies.FactoryPractice$Problem2'
 */
public class FactoryPractice {

    /*
     * ===================== Problem 1：Shape Factory =====================
     * 实现 ShapeFactory.create(type, dims)，返回对应的 Shape。
     *
     * 支持的类型（type 不区分大小写）：
     *   circle  dims=[r]      面积 = PI * r * r
     *   rect    dims=[w, h]   面积 = w * h
     *   square  dims=[side]   面积 = side * side
     *
     * 要求：
     *   1. 不能用长长的 if-else / switch 判断类型，用 Map 注册（Map<String, Function<double[], Shape>>）
     *   2. 需要自己写 Circle / Rect / Square 三个子类
     *   3. 不支持的类型抛 UnsupportedShapeException，消息为 "Unsupported shape: <原始输入的type>"
     *
     * 输入：第一行 N，之后 N 行，每行 "type 数字..."
     * 样例输入：
     *   3
     *   circle 1
     *   rect 2 3
     *   triangle 3 4 5
     * 样例输出：
     *   circle area=3.14
     *   rect area=6.00
     *   Unsupported shape: triangle
     */
    static class Problem1 {
        /** 题目给的 */
        static abstract class Shape {
            public abstract double area();
        }

        static class UnsupportedShapeException extends Exception {
            public UnsupportedShapeException(String message) {
                super(message);
            }
        }

        /** 从这里开始写 */
        static class Circle extends Shape {
            private final double r;
            Circle(double r) {
                this.r = r;
            }
            @Override
            public double area() {
                return 0;
            }
        }
        static class ShapeFactory {
            Map<String, Function<double[], Shape>> map = new ConcurrentHashMap<>();

            ShapeFactory() {

            }

            public static Shape create(String type, double[] dims) throws UnsupportedShapeException {

                throw new UnsupportedOperationException("TODO");
            }

        }

        /** 测试代码 */
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                String[] p = in.nextLine().split(" ");
                double[] dims = new double[p.length - 1];
                for (int i = 1; i < p.length; i++) {
                    dims[i - 1] = Double.parseDouble(p[i]);
                }
                try {
                    Shape s = ShapeFactory.create(p[0], dims);
                    System.out.println(String.format(java.util.Locale.US, "%s area=%.2f", p[0], s.area()));
                } catch (UnsupportedShapeException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    /*
     * ===================== Problem 2：Notification Factory（单例 + Supplier）=====================
     * 实现单例 NotificationFactory：
     *   getInstance()                                    返回唯一实例
     *   register(String channel, Supplier<Notification>) 注册渠道
     *   create(String channel)                           返回 supplier.get()
     *
     * 要求：
     *   1. 必须是单例（main 里会检查 getInstance() 两次是否同一个对象）
     *   2. channel 不区分大小写（"SMS" 和 "sms" 是同一个渠道）
     *   3. register 时 channel 为 null/空白，或 supplier 为 null：抛 IllegalArgumentException("Invalid registration")
     *   4. create 未注册的渠道：抛 IllegalArgumentException("Unknown channel: <原始输入>")
     *   5. 注册表要线程安全
     *
     * 输入：第一行 N，之后 N 行，每行 "channel message（message 里可以有空格）"
     * 样例输入：
     *   3
     *   email Hello World
     *   SMS Your code is 123
     *   push Hi
     * 样例输出：
     *   [EMAIL] Hello World
     *   [SMS] Your code is 123
     *   Unknown channel: push
     */
    static class Problem2 {
        /** 题目给的 */
        interface Notification {
            String send(String message);
        }

        /** 从这里开始写 */
        static class Email implements Notification {

            @Override
            public String send (String message) {
                return message;
            }
        }
        static class NotificationFactory {
            private final static NotificationFactory INSTANCE = new NotificationFactory();

            NotificationFactory() {
//                if (INSTANCE != null) {
//                    throw new Exception("Singleton!");
//                }
            }
            public static NotificationFactory getInstance() {
                if (INSTANCE != null) {
                    return INSTANCE;
                }
                throw new UnsupportedOperationException("TODO");
            }

            public void register(String channel, Supplier<Notification> supplier) {
                throw new UnsupportedOperationException("TODO");
            }

            public Notification create(String channel) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
        public static void main(String[] args) {
            NotificationFactory factory = NotificationFactory.getInstance();
            factory.register("email", () -> msg -> "[EMAIL] " + msg);
            factory.register("sms", () -> msg -> "[SMS] " + msg);
            if (factory != NotificationFactory.getInstance()) {
                System.out.println("Not a singleton");
                return;
            }

            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                String[] p = in.nextLine().split(" ", 2);
                try {
                    System.out.println(factory.create(p[0]).send(p[1]));
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}
