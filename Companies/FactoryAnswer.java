package Companies;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * FactoryPractice.java 的参考答案。题目描述在 FactoryPractice.java 里。
 */
public class FactoryAnswer {

    static class Problem1 {
        static abstract class Shape {
            public abstract double area();
        }

        static class UnsupportedShapeException extends Exception {
            public UnsupportedShapeException(String message) {
                super(message);
            }
        }

        static class Circle extends Shape {
            private final double r;

            Circle(double r) {
                this.r = r;
            }

            @Override
            public double area() {
                return Math.PI * r * r;
            }
        }

        static class Rect extends Shape {
            private final double w, h;

            Rect(double w, double h) {
                this.w = w;
                this.h = h;
            }

            @Override
            public double area() {
                return w * h;
            }
        }

        static class Square extends Shape {
            private final double side;

            Square(double side) {
                this.side = side;
            }

            @Override
            public double area() {
                return side * side;
            }
        }

        static class ShapeFactory {
            // 用 Map 注册代替 if-else：新增类型只需加一行，不用改 create
            private static final Map<String, Function<double[], Shape>> REGISTRY = new HashMap<>();

            static {
                REGISTRY.put("circle", d -> new Circle(d[0]));
                REGISTRY.put("rect", d -> new Rect(d[0], d[1]));
                REGISTRY.put("square", d -> new Square(d[0]));
            }

            public static Shape create(String type, double[] dims) throws UnsupportedShapeException {
                Function<double[], Shape> f = type == null ? null : REGISTRY.get(type.toLowerCase());
                if (f == null) {
                    throw new UnsupportedShapeException("Unsupported shape: " + type);
                }
                return f.apply(dims);
            }
        }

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
                    System.out.println(String.format(Locale.US, "%s area=%.2f", p[0], s.area()));
                } catch (UnsupportedShapeException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    static class Problem2 {
        interface Notification {
            String send(String message);
        }

        static class NotificationFactory {
            private static final NotificationFactory INSTANCE = new NotificationFactory();

            // ConcurrentHashMap：线程安全；key 统一转小写实现不区分大小写
            private final Map<String, Supplier<Notification>> registry = new ConcurrentHashMap<>();

            private NotificationFactory() {
            }

            public static NotificationFactory getInstance() {
                return INSTANCE;
            }

            public void register(String channel, Supplier<Notification> supplier) {
                if (channel == null || channel.trim().isEmpty() || supplier == null) {
                    throw new IllegalArgumentException("Invalid registration");
                }
                registry.put(channel.trim().toLowerCase(), supplier);
            }

            public Notification create(String channel) {
                Supplier<Notification> s = channel == null ? null : registry.get(channel.trim().toLowerCase());
                if (s == null) {
                    throw new IllegalArgumentException("Unknown channel: " + channel);
                }
                return s.get();
            }
        }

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
