package Companies;

import java.util.Scanner;

/**
 * Builder 模式练习（2 题）。参考答案见 BuilderAnswer.java，先自己写！
 *
 * 运行：
 *   javac -d /tmp/out Companies/BuilderPractice.java
 *   java -cp /tmp/out 'Companies.BuilderPractice$Problem1'
 *   java -cp /tmp/out 'Companies.BuilderPractice$Problem2'
 */
public class BuilderPractice {

    /*
     * ===================== Problem 1：不可变的 User =====================
     * 实现 User 和它的内部类 User.Builder：
     *   字段：name（必填）、age（可选，没设置就是 null）、email（可选）
     *   Builder 的 name / age / email 方法返回 Builder 本身（链式调用）
     *   build() 校验后返回 User：
     *     name 为 null 或空白 -> IllegalStateException("name is required")
     *     age 设置了且 < 0    -> IllegalStateException("age must be non-negative")
     *     （先校验 name，再校验 age）
     *   toString 格式：User{name=Tom, age=20, email=tom@x.com}   没设置的字段显示 null
     *
     * 要求：
     *   1. User 不可变：字段 final，没有 setter，构造函数 private（只能通过 Builder 创建）
     *   2. User 的构造函数接收 Builder
     *
     * 样例输入（每行若干 key=value，用空格隔开）：
     *   3
     *   name=Tom age=20 email=tom@x.com
     *   age=5
     *   name=Amy age=-1
     * 样例输出：
     *   User{name=Tom, age=20, email=tom@x.com}
     *   name is required
     *   age must be non-negative
     */
    static class Problem1 {
        /** 从这里开始写 */
        static class User {
            static class Builder {
                Builder name(String name) {
                    return this;
                }

                Builder age(int age) {
                    return this;
                }

                Builder email(String email) {
                    return this;
                }

                User build() {
                    throw new UnsupportedOperationException("TODO");
                }
            }
        }

        /** 测试代码 */
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                User.Builder b = new User.Builder();
                for (String kv : in.nextLine().split(" ")) {
                    String[] p = kv.split("=", 2);
                    switch (p[0]) {
                        case "name":
                            b.name(p[1]);
                            break;
                        case "age":
                            b.age(Integer.parseInt(p[1]));
                            break;
                        case "email":
                            b.email(p[1]);
                            break;
                        default:
                            break;
                    }
                }
                try {
                    System.out.println(b.build());
                } catch (IllegalStateException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    /*
     * ===================== Problem 2：SQL 查询构造器 =====================
     * 实现 QueryBuilder（链式调用，每个方法返回 this）：
     *   select(String... cols)  默认 "*"
     *   from(String table)      必填
     *   where(String cond)      可调用多次，用 " AND " 连接
     *   orderBy(String col)     可选
     *   limit(int n)            可选；n <= 0 时立刻抛 IllegalArgumentException("limit must be positive")
     *   build()                 返回 SQL 字符串；没有 from 抛 IllegalStateException("from is required")
     *
     * 输出格式（没设置的部分整段省略）：
     *   SELECT a, b FROM t WHERE c1 AND c2 ORDER BY x LIMIT 10
     *
     * 样例输入（每行是用 ; 分隔的 key=value）：
     *   3
     *   select=id,name;from=users;where=age > 18;where=active = 1;orderBy=name;limit=10
     *   from=orders
     *   select=id;limit=0
     * 样例输出：
     *   SELECT id, name FROM users WHERE age > 18 AND active = 1 ORDER BY name LIMIT 10
     *   SELECT * FROM orders
     *   limit must be positive
     */
    static class Problem2 {
        /** 从这里开始写 */
        static class QueryBuilder {
            QueryBuilder select(String... cols) {
                return this;
            }

            QueryBuilder from(String table) {
                return this;
            }

            QueryBuilder where(String cond) {
                return this;
            }

            QueryBuilder orderBy(String col) {
                return this;
            }

            QueryBuilder limit(int n) {
                return this;
            }

            String build() {
                throw new UnsupportedOperationException("TODO");
            }
        }

        /** 测试代码 */
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int n = Integer.parseInt(in.nextLine());
            while (n-- > 0) {
                QueryBuilder b = new QueryBuilder();
                try {
                    for (String part : in.nextLine().split(";")) {
                        String[] kv = part.split("=", 2);
                        switch (kv[0]) {
                            case "select":
                                b.select(kv[1].split(","));
                                break;
                            case "from":
                                b.from(kv[1]);
                                break;
                            case "where":
                                b.where(kv[1]);
                                break;
                            case "orderBy":
                                b.orderBy(kv[1]);
                                break;
                            case "limit":
                                b.limit(Integer.parseInt(kv[1]));
                                break;
                            default:
                                break;
                        }
                    }
                    System.out.println(b.build());
                } catch (IllegalStateException | IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}
