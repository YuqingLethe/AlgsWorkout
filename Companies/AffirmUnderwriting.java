package Companies;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;
import com.google.gson.annotations.SerializedName;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

/**
 * 有两道题，第一道是有两种event type： fraud_flag 和 underwriting。我们要针对PII data给出PII的数量，只算underwriting的，
 * 而且credit——score不算PII。
 * 已经给的代码有一些错误，比如没有type check，另外customerDetails fields写的也不全。不过代码已经表示了用Set来解决
 * 写完第一题已经过去30min 10:29am
 *
 * 第二道题，在上面的基础上detectSuspicious customer detail field values
 * fraud_flag里面的所有field都算suspicious
 * underwriting里面只要有suspecious field，整个customer details所有field都算suspicous，但是注意credit_score不算。
 * 写完第二题回答完问题是10:49am
 *
 * 写完代码问我：1. 有没有skipped test case可以加上，因为第二题只有一个test case。
 * 我回答了：A。value为空或者empty string的情况，并且现场加上了isBlank的check
 * B.sanitize
 * C. other types of event type should be skipped in handleEvent()这个
 * 然后面试官提醒credit score的处理。天啊刚才第一题就给我提醒过了我又忘了！！！因为第一题我没展开event type的说明，这信息量真是太大了。。。
 * 我回答要exclude credit score，说这就要写代码；他跟我说不用写。但是问我test case怎么设计。还好我的经验是不好说清楚的就写，
 * 于是各种comment然后写出了三个连续的event，并每一个标出expected result。这样就很清楚了。
 *
 *
 * 然后问我如果上production怎么办还要干点啥
 * 我回答unit test，e2e test，sanitize test，main function编程API controller
 * 然后面试官问你这个suspiciousFields这么处理吗要不要保存一下，我才想起来要persistent
 */
public class AffirmUnderwriting {

    record Event(
            @SerializedName("event_type") String eventType,
            @SerializedName("loan_amount") Integer loanAmount,
            @SerializedName("customer_details") Map<String, String> customerDetails
    ) {}

    static class FraudDetector {
        private final Set<String> suspiciousFields = new HashSet<>();
        public String handleEvent(Event event) {
            // Fraud-flag type
            if (event.eventType().equals("fraud_flag")) {
                addAllFields(event);
                return "";
            }
            // underwriting type
            for (String field: event.customerDetails().keySet()) {
                String value = event.customerDetails().get(field);
                if (!value.isBlank() && suspiciousFields.contains(value)) {
                    addAllFields(event);
                    return "1";
                }
            }
            // TODO: skip other types of event
            // todo: sanitize "><_$''" + trim

            // Credit Score Test Case:
            // fraut event phone 1 -> ""
            // udnerwritng phone 1 + credit score score1 -> 1
            // understadng credit scrore  score 1 -> 0

            return "0";
        }

        private void addAllFields(Event event) {
            for(String fieldName: event.customerDetails().keySet()) {
                if (event.customerDetails().get(fieldName).isBlank()) {
                    continue;
                }
                suspiciousFields.add(event.customerDetails().get(fieldName));
            }
        }
    }
    public static class Main {

        public static void main(String[] args) throws IOException {
            var service = new FraudDetector();

            String input = new String(System.in.readAllBytes(), StandardCharsets.UTF_8);

            Type eventListType = new TypeToken<List<Event>>(){}.getType();
            Gson gson = new GsonBuilder()
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    .create();

            List<Event> events = gson.fromJson(input, eventListType);

            events.forEach(event -> System.out.println(service.handleEvent(event)));
        }
    }
}
