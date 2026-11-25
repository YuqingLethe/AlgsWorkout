package Companies;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Locale;
import java.util.Scanner;

/**
 * DecoratorPractice.java 的参考答案。题目描述在 DecoratorPractice.java 里。
 */
public class DecoratorAnswer {

    static class Problem1 {
        interface Beverage {
            String description();

            double cost();
        }

        static class Espresso implements Beverage {
            @Override
            public String description() {
                return "Espresso";
            }

            @Override
            public double cost() {
                return 2.00;
            }
        }

        static class Tea implements Beverage {
            @Override
            public String description() {
                return "Tea";
            }

            @Override
            public double cost() {
                return 1.50;
            }
        }

        /** 装饰器基类：和被装饰对象实现同一个接口，并持有它（"is-a" 加 "has-a"） */
        static abstract class BeverageDecorator implements Beverage {
            protected final Beverage inner;

            BeverageDecorator(Beverage inner) {
                this.inner = inner;
            }
        }

        static class Milk extends BeverageDecorator {
            Milk(Beverage inner) {
                super(inner);
            }

            @Override
            public String description() {
                return inner.description() + ", Milk";
            }

            @Override
            public double cost() {
                return inner.cost() + 0.50;
            }
        }

        static class Sugar extends BeverageDecorator {
            Sugar(Beverage inner) {
                super(inner);
            }

            @Override
            public String description() {
                return inner.description() + ", Sugar";
            }

            @Override
            public double cost() {
                return inner.cost() + 0.20;
            }
        }

        static class Whip extends BeverageDecorator {
            Whip(Beverage inner) {
                super(inner);
            }

            @Override
            public String description() {
                return inner.description() + ", Whip";
            }

            @Override
            public double cost() {
                return inner.cost() + 0.70;
            }
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                String[] p = in.nextLine().split(" ");
                Beverage b = p[0].equals("tea") ? new Tea() : new Espresso();
                for (int i = 1; i < p.length; i++) {
                    switch (p[i]) {
                        case "milk":
                            b = new Milk(b);
                            break;
                        case "sugar":
                            b = new Sugar(b);
                            break;
                        case "whip":
                            b = new Whip(b);
                            break;
                        default:
                            break;
                    }
                }
                System.out.println(String.format(Locale.US, "%s = %.2f", b.description(), b.cost()));
            }
        }
    }

    static class Problem2 {
        interface DataSource {
            String read();

            void write(String data);
        }

        static class InMemorySource implements DataSource {
            private String data = "";

            public String read() {
                return data;
            }

            public void write(String data) {
                this.data = data;
            }

            String raw() {
                return data;
            }
        }

        static abstract class DataSourceDecorator implements DataSource {
            protected final DataSource inner;

            DataSourceDecorator(DataSource inner) {
                this.inner = inner;
            }
        }

        static class EncryptionDecorator extends DataSourceDecorator {
            EncryptionDecorator(DataSource inner) {
                super(inner);
            }

            @Override
            public void write(String data) {
                inner.write(shift(data, 1)); // 先自己处理，再交给内层
            }

            @Override
            public String read() {
                return shift(inner.read(), -1); // 先让内层读，再自己还原
            }

            private static String shift(String s, int delta) {
                StringBuilder sb = new StringBuilder(s.length());
                for (char c : s.toCharArray()) {
                    sb.append((char) (c + delta));
                }
                return sb.toString();
            }
        }

        static class Base64Decorator extends DataSourceDecorator {
            Base64Decorator(DataSource inner) {
                super(inner);
            }

            @Override
            public void write(String data) {
                inner.write(Base64.getEncoder().encodeToString(data.getBytes(StandardCharsets.UTF_8)));
            }

            @Override
            public String read() {
                return new String(Base64.getDecoder().decode(inner.read()), StandardCharsets.UTF_8);
            }
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                String[] p = in.nextLine().split(" ", 2);
                InMemorySource storage = new InMemorySource();
                DataSource ds = storage;
                for (String name : p[0].split(",")) {
                    ds = name.equals("enc") ? new EncryptionDecorator(ds) : new Base64Decorator(ds);
                }
                ds.write(p[1]);
                System.out.println("stored=" + storage.raw() + " read=" + ds.read());
            }
        }
    }
}
