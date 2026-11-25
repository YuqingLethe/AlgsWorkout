package Companies;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * AdapterPractice.java 的参考答案。题目描述在 AdapterPractice.java 里。
 */
public class AdapterAnswer {

    static class Problem1 {
        interface PaymentProcessor {
            boolean pay(String user, double amountDollars);
        }

        static class OldGateway {
            int lastCents;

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

        /** 对象适配器：用组合持有被适配者，对外实现目标接口 */
        static class GatewayAdapter implements PaymentProcessor {
            private final OldGateway gateway;

            GatewayAdapter(OldGateway gateway) {
                this.gateway = gateway;
            }

            @Override
            public boolean pay(String user, double amountDollars) {
                if (amountDollars <= 0) {
                    throw new IllegalArgumentException("Invalid amount");
                }
                // 19.99 * 100 = 1998.9999999999998，强转 int 会变 1998，必须先 Math.round
                int cents = (int) Math.round(amountDollars * 100);
                return gateway.charge(user, cents) == 0;
            }
        }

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

    static class Problem2 {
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

        static class CursorIterator implements Iterator<String> {
            private final LegacyCursor cursor;

            CursorIterator(LegacyCursor cursor) {
                this.cursor = cursor;
            }

            @Override
            public boolean hasNext() {
                return cursor.hasMore(); // 只查询，不消耗
            }

            @Override
            public String next() {
                if (!cursor.hasMore()) {
                    throw new NoSuchElementException("No more elements"); // Iterator 约定，而不是返回旧代码的 null
                }
                return cursor.fetch();
            }
        }

        static class CursorIterable implements Iterable<String> {
            private final LegacyCursor cursor;
            private boolean consumed = false;

            CursorIterable(LegacyCursor cursor) {
                this.cursor = cursor;
            }

            @Override
            public Iterator<String> iterator() {
                if (consumed) {
                    throw new IllegalStateException("Already consumed");
                }
                consumed = true;
                return new CursorIterator(cursor);
            }
        }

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
