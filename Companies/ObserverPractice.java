package Companies;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/**
 * Observer 模式练习（2 题）。参考答案见 ObserverAnswer.java，先自己写！
 *
 * 运行：
 *   javac -d /tmp/out Companies/ObserverPractice.java
 *   java -cp /tmp/out 'Companies.ObserverPractice$Problem1'
 *   java -cp /tmp/out 'Companies.ObserverPractice$Problem2'
 */
public class ObserverPractice {

    /*
     * ===================== Problem 1：股票报价 =====================
     * 实现 StockTicker（Subject）：
     *   subscribe(Observer)     订阅；同一个 observer 重复订阅只算一次
     *   unsubscribe(Observer)   取消订阅；没订阅过的 observer 直接忽略
     *   publish(double price)   按订阅顺序通知所有 observer
     *
     * 样例输入（命令：subscribe 名字 / unsubscribe 名字 / publish 价格）：
     *   7
     *   subscribe A
     *   subscribe B
     *   subscribe A
     *   publish 100
     *   unsubscribe A
     *   publish 120.5
     *   unsubscribe C
     * 样例输出：
     *   A received 100.00
     *   B received 100.00
     *   B received 120.50
     */
    static class Problem1 {
        /** 题目给的 */
        interface Observer {
            void update(double price);
        }

        /** 从这里开始写 */
        static class StockTicker {
            void subscribe(Observer o) {
                throw new UnsupportedOperationException("TODO");
            }

            void unsubscribe(Observer o) {
                throw new UnsupportedOperationException("TODO");
            }

            void publish(double price) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
        public static void main(String[] args) {
            StockTicker ticker = new StockTicker();
            Map<String, Observer> named = new HashMap<>();
            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                String[] p = in.nextLine().split(" ");
                switch (p[0]) {
                    case "subscribe":
                        ticker.subscribe(named.computeIfAbsent(p[1], Problem1::observer));
                        break;
                    case "unsubscribe":
                        ticker.unsubscribe(named.computeIfAbsent(p[1], Problem1::observer));
                        break;
                    case "publish":
                        ticker.publish(Double.parseDouble(p[1]));
                        break;
                    default:
                        break;
                }
            }
        }

        private static Observer observer(String name) {
            return price -> System.out.println(String.format(Locale.US, "%s received %.2f", name, price));
        }
    }

    /*
     * ===================== Problem 2：EventBus（通知过程中取消订阅）=====================
     * 实现 EventBus：
     *   subscribe(topic, listener)     订阅某个 topic
     *   unsubscribe(topic, listener)   取消订阅
     *   publish(topic, message)        通知该 topic 下所有 listener，按订阅顺序
     *
     * 要求：
     *   1. 没有任何订阅者的 topic，publish 不报错、不输出
     *   2. 陷阱：listener 可能在 onEvent 里取消订阅自己（看 main 里的 once）。
     *      如果直接遍历 ArrayList 会抛 ConcurrentModificationException 或漏通知后面的 listener。
     *      本轮通知应该照常通知到所有"通知开始时"的订阅者，下一轮才不再通知 once。
     *
     * 样例输入（每行 "topic message"）：
     *   4
     *   news Hello
     *   news World
     *   sport Goal
     *   tech Nothing
     * 样例输出：
     *   L1 got Hello
     *   ONCE got Hello
     *   L3 got Hello
     *   L1 got World
     *   L3 got World
     *   S1 got Goal
     */
    static class Problem2 {
        /** 题目给的 */
        interface Listener {
            void onEvent(String message);
        }

        /** 从这里开始写 */
        static class EventBus {
            void subscribe(String topic, Listener l) {
                throw new UnsupportedOperationException("TODO");
            }

            void unsubscribe(String topic, Listener l) {
                throw new UnsupportedOperationException("TODO");
            }

            void publish(String topic, String message) {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
        public static void main(String[] args) {
            EventBus bus = new EventBus();
            bus.subscribe("news", m -> System.out.println("L1 got " + m));
            Listener once = new Listener() {
                @Override
                public void onEvent(String m) {
                    System.out.println("ONCE got " + m);
                    bus.unsubscribe("news", this);
                }
            };
            bus.subscribe("news", once);
            bus.subscribe("news", m -> System.out.println("L3 got " + m));
            bus.subscribe("sport", m -> System.out.println("S1 got " + m));

            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                String[] p = in.nextLine().split(" ", 2);
                bus.publish(p[0], p[1]);
            }
        }
    }
}
