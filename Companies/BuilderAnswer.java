package Companies;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * BuilderPractice.java 的参考答案。题目描述在 BuilderPractice.java 里。
 */
public class BuilderAnswer {

    static class Problem1 {
        static class User {
            private final String name;
            private final Integer age;
            private final String email;

            private User(Builder b) {
                this.name = b.name;
                this.age = b.age;
                this.email = b.email;
            }

            @Override
            public String toString() {
                return "User{name=" + name + ", age=" + age + ", email=" + email + "}";
            }

            static class Builder {
                private String name;
                private Integer age;
                private String email;

                Builder name(String name) {
                    this.name = name;
                    return this;
                }

                Builder age(int age) {
                    this.age = age;
                    return this;
                }

                Builder email(String email) {
                    this.email = email;
                    return this;
                }

                // 校验放在 build() 里，而不是 setter 里：这样不管 set 的顺序，最后统一检查
                User build() {
                    if (name == null || name.trim().isEmpty()) {
                        throw new IllegalStateException("name is required");
                    }
                    if (age != null && age < 0) {
                        throw new IllegalStateException("age must be non-negative");
                    }
                    return new User(this);
                }
            }
        }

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

    static class Problem2 {
        static class QueryBuilder {
            private String[] columns = {"*"};
            private String table;
            private final List<String> conditions = new ArrayList<>();
            private String orderBy;
            private Integer limit;

            QueryBuilder select(String... cols) {
                if (cols.length > 0) {
                    this.columns = cols;
                }
                return this;
            }

            QueryBuilder from(String table) {
                this.table = table;
                return this;
            }

            QueryBuilder where(String cond) {
                this.conditions.add(cond);
                return this;
            }

            QueryBuilder orderBy(String col) {
                this.orderBy = col;
                return this;
            }

            QueryBuilder limit(int n) {
                if (n <= 0) {
                    throw new IllegalArgumentException("limit must be positive");
                }
                this.limit = n;
                return this;
            }

            String build() {
                if (table == null || table.trim().isEmpty()) {
                    throw new IllegalStateException("from is required");
                }
                StringBuilder sb = new StringBuilder("SELECT ")
                        .append(String.join(", ", columns))
                        .append(" FROM ").append(table);
                if (!conditions.isEmpty()) {
                    sb.append(" WHERE ").append(String.join(" AND ", conditions));
                }
                if (orderBy != null) {
                    sb.append(" ORDER BY ").append(orderBy);
                }
                if (limit != null) {
                    sb.append(" LIMIT ").append(limit);
                }
                return sb.toString();
            }
        }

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
