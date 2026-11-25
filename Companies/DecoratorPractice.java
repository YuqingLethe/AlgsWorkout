package Companies;

import java.util.Locale;
import java.util.Scanner;

/**
 * Decorator 模式练习（2 题）。参考答案见 DecoratorAnswer.java，先自己写！
 *
 * 运行：
 *   javac -d /tmp/out Companies/DecoratorPractice.java
 *   java -cp /tmp/out 'Companies.DecoratorPractice$Problem1'
 *   java -cp /tmp/out 'Companies.DecoratorPractice$Problem2'
 */
public class DecoratorPractice {

    /*
     * ===================== Problem 1：咖啡加料 =====================
     * 基础饮品：
     *   Espresso  描述 "Espresso"  价格 2.00
     *   Tea       描述 "Tea"       价格 1.50
     * 配料（装饰器，构造函数接收一个 Beverage，包装它）：
     *   Milk   +0.50，描述追加 ", Milk"
     *   Sugar  +0.20，描述追加 ", Sugar"
     *   Whip   +0.70，描述追加 ", Whip"
     *
     * 要求：
     *   1. 装饰器本身也是 Beverage，所以可以层层嵌套，同一种配料可以加多次
     *   2. 装饰器不能自己写死基础价格，价格 = 被包装对象的价格 + 配料价格
     *   3. 建议抽一个 abstract BeverageDecorator，避免三个配料类重复保存 inner
     *
     * 输入：第一行 N，之后 N 行，每行 "基础饮品 配料 配料 ..."（配料可以没有）
     * 样例输入：
     *   3
     *   espresso milk sugar
     *   tea whip
     *   espresso milk milk
     * 样例输出：
     *   Espresso, Milk, Sugar = 2.70
     *   Tea, Whip = 2.20
     *   Espresso, Milk, Milk = 3.00
     */
    static class Problem1 {
        /** 题目给的 */
        interface Beverage {
            String description();

            double cost();
        }

        /** 从这里开始写 */
        static class Espresso implements Beverage {
            public String description() {
                throw new UnsupportedOperationException("TODO");
            }

            public double cost() {
                throw new UnsupportedOperationException("TODO");
            }
        }

        static class Tea implements Beverage {
            public String description() {
                throw new UnsupportedOperationException("TODO");
            }

            public double cost() {
                throw new UnsupportedOperationException("TODO");
            }
        }

        static class Milk implements Beverage {
            Milk(Beverage inner) {
            }

            public String description() {
                throw new UnsupportedOperationException("TODO");
            }

            public double cost() {
                throw new UnsupportedOperationException("TODO");
            }
        }

        static class Sugar implements Beverage {
            Sugar(Beverage inner) {
            }

            public String description() {
                throw new UnsupportedOperationException("TODO");
            }

            public double cost() {
                throw new UnsupportedOperationException("TODO");
            }
        }

        static class Whip implements Beverage {
            Whip(Beverage inner) {
            }

            public String description() {
                throw new UnsupportedOperationException("TODO");
            }

            public double cost() {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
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

    /*
     * ===================== Problem 2：数据源装饰器（顺序很重要）=====================
     * DataSource 是读写接口，InMemorySource 是最底层的存储（题目给的）。
     * 实现两个装饰器：
     *   EncryptionDecorator   write：每个字符的 char 值 +1 再交给内层；read：内层读出来后每个字符 -1
     *   Base64Decorator       write：UTF-8 字节做 Base64 编码再交给内层；read：内层读出来后解码
     *
     * 要求：
     *   1. 两个装饰器都实现 DataSource，只通过内层的 read/write 访问数据，不能碰 InMemorySource 的 raw
     *   2. 先写 abstract DataSourceDecorator 保存 inner
     *   3. 顺序：main 里先列出的装饰器离存储最近（内层），后列出的在最外层。
     *      write 时数据从最外层开始，一层层往里处理；read 反过来。
     *
     * 输入：第一行 N，之后 N 行，每行 "装饰器列表 文本"，装饰器用逗号分隔（enc、b64）
     * 输出：每行 "stored=<底层存的原始内容> read=<读回的内容>"
     * 样例输入：
     *   4
     *   enc hello
     *   b64 hello
     *   enc,b64 hello
     *   b64,enc hello
     * 样例输出：
     *   stored=ifmmp read=hello
     *   stored=aGVsbG8= read=hello
     *   stored=bHWtcH9> read=hello
     *   stored=aWZtbXA= read=hello
     */
    static class Problem2 {
        /** 题目给的 */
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

        /** 从这里开始写 */
        static class EncryptionDecorator implements DataSource {
            EncryptionDecorator(DataSource inner) {
            }

            public String read() {
                throw new UnsupportedOperationException("TODO");
            }

            public void write(String data) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        static class Base64Decorator implements DataSource {
            Base64Decorator(DataSource inner) {
            }

            public String read() {
                throw new UnsupportedOperationException("TODO");
            }

            public void write(String data) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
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
