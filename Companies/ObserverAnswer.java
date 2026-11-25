package Companies;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * ObserverPractice.java 的参考答案。题目描述在 ObserverPractice.java 里。
 */
public class ObserverAnswer {

    static class Problem1 {
        interface Observer {
            void update(double price);
        }

        static class StockTicker {
            // ArrayList 保证订阅顺序
            private final List<Observer> observers = new ArrayList<>();

            void subscribe(Observer o) {
                if (o != null && !observers.contains(o)) {
                    observers.add(o);
                }
            }

            void unsubscribe(Observer o) {
                observers.remove(o);
            }

            void publish(double price) {
                // 遍历副本：observer 在 update 里取消订阅也不会出问题
                for (Observer o : new ArrayList<>(observers)) {
                    o.update(price);
                }
            }
        }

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

    static class Problem2 {
        interface Listener {
            void onEvent(String message);
        }

        static class EventBus {
            // CopyOnWriteArrayList 的迭代器遍历的是快照：
            // 遍历过程中 remove 不会抛 ConcurrentModificationException，也不会漏掉后面的 listener
            private final Map<String, List<Listener>> topics = new ConcurrentHashMap<>();

            void subscribe(String topic, Listener l) {
                topics.computeIfAbsent(topic, t -> new CopyOnWriteArrayList<>()).add(l);
            }

            void unsubscribe(String topic, Listener l) {
                List<Listener> ls = topics.get(topic);
                if (ls != null) {
                    ls.remove(l);
                }
            }

            void publish(String topic, String message) {
                List<Listener> ls = topics.get(topic);
                if (ls == null) {
                    return;
                }
                for (Listener l : ls) {
                    l.onEvent(message);
                }
            }
        }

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
