package Companies;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Adapter 模式练习（2 题）。参考答案见 AdapterAnswer.java，先自己写！
 *
 * 运行：
 *   javac -d /tmp/out Companies/AdapterPractice.java
 *   java -cp /tmp/out 'Companies.AdapterPractice$Problem1'
 *   java -cp /tmp/out 'Companies.AdapterPractice$Problem2'
 */
public class AdapterPractice {

    /*
     * ===================== Problem 1：支付网关适配 =====================
     * 系统里统一使用 PaymentProcessor 接口（目标接口），
     * 但现在要接入一个老的第三方 OldGateway（被适配者，不能改它的代码）。
     * 实现 GatewayAdapter implements PaymentProcessor：
     *
     *   pay(user, amountDollars):
     *     1. amountDollars <= 0：抛 IllegalArgumentException("Invalid amount")，不要调用网关
     *     2. 金额从美元转成分，要四舍五入（19.99 必须变成 1999，不能是 1998）
     *     3. 调用 OldGateway.charge(user, cents)，返回码 0 表示成功，其他都是失败
     *
     * 要求：
     *   用组合（对象适配器）：GatewayAdapter 里持有一个 OldGateway，不要 extends OldGateway
     *
     * 输入：第一行 N，之后 N 行，每行 "user amount"
     * 输出：成功 "user OK <网关实际收到的分>"；失败 "user FAILED <分>"；金额非法打印异常消息
     * 样例输入：
     *   4
     *   alice 19.99
     *   bob 1500.00
     *   bad 5
     *   carl -3
     * 样例输出：
     *   alice OK 1999
     *   bob FAILED 150000
     *   bad FAILED 500
     *   Invalid amount
     */
    static class Problem1 {
        /** 目标接口，题目给的 */
        interface PaymentProcessor {
            boolean pay(String user, double amountDollars);
        }

        /** 被适配者，题目给的，不能改 */
        static class OldGateway {
            int lastCents;

            /** 返回 0 成功；1 超过限额（> 100000 分）；2 账户被拒（账户名以 bad 开头） */
            int charge(String account, int cents) {
                lastCents = cents;
                if (account.startsWith("bad")) {
                    return 2;
                }
                if (cents > 100000) {
                    return 1;
                }
                return 0;
            }
        }

        /** 从这里开始写 */
        static class GatewayAdapter implements PaymentProcessor {
            GatewayAdapter(OldGateway gateway) {
            }

            @Override
            public boolean pay(String user, double amountDollars) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
        public static void main(String[] args) {
            OldGateway gateway = new OldGateway();
            PaymentProcessor processor = new GatewayAdapter(gateway);
            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                String[] p = in.nextLine().split(" ");
                try {
                    boolean ok = processor.pay(p[0], Double.parseDouble(p[1]));
                    System.out.println(p[0] + (ok ? " OK " : " FAILED ") + gateway.lastCents);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    /*
     * ===================== Problem 2：把老式游标适配成 Iterator / Iterable =====================
     * LegacyCursor 是老代码（不能改）：hasMore() 判断是否还有，fetch() 取下一个，取完后 fetch() 返回 null。
     * 目标：让它能用在 for-each 里（需要 Iterable<String>）。
     *
     * 实现：
     *   CursorIterator implements Iterator<String>
     *     hasNext()  委托给 hasMore()，调用多少次都不能消耗元素
     *     next()     没有元素时抛 NoSuchElementException("No more elements")，否则返回 fetch()
     *   CursorIterable implements Iterable<String>
     *     iterator() 第一次调用返回 CursorIterator；
     *                因为游标只能消费一次，再次调用抛 IllegalStateException("Already consumed")
     *
     * 输入：一行，空格分隔的单词
     * 样例输入：
     *   a b c
     * 样例输出：
     *   0: a
     *   1: b
     *   2: c
     *   Already consumed
     *   No more elements
     */
    static class Problem2 {
        /** 被适配者，题目给的，不能改 */
        static class LegacyCursor {
            private final String[] items;
            private int pos = 0;

            LegacyCursor(String[] items) {
                this.items = items;
            }

            boolean hasMore() {
                return pos < items.length;
            }

            String fetch() {
                return pos < items.length ? items[pos++] : null;
            }
        }

        /** 从这里开始写 */
        static class CursorIterator implements Iterator<String> {
            CursorIterator(LegacyCursor cursor) {
            }

            @Override
            public boolean hasNext() {
                throw new UnsupportedOperationException("TODO");
            }

            @Override
            public String next() {
                throw new UnsupportedOperationException("TODO");
            }
        }

        static class CursorIterable implements Iterable<String> {
            CursorIterable(LegacyCursor cursor) {
            }

            @Override
            public Iterator<String> iterator() {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            LegacyCursor cursor = new LegacyCursor(in.nextLine().split(" "));
            CursorIterable iterable = new CursorIterable(cursor);

            int i = 0;
            for (String w : iterable) {
                System.out.println(i++ + ": " + w);
            }
            try {
                iterable.iterator();
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
            try {
                new CursorIterator(cursor).next();
            } catch (NoSuchElementException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
