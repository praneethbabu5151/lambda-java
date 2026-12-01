package demo;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ValidateOrderHandler
        implements RequestHandler<Map<String, Object>, Map<String, Object>> {

    @Override
    public Map<String, Object> handleRequest(Map<String, Object> input, Context context) {
        context.getLogger().log("Input: " + input);

        String orderId = Optional.ofNullable((String) input.get("orderId"))
                .orElseThrow(() -> new IllegalArgumentException("orderId missing"));

        double amount = ((Number) input.getOrDefault("amount", 0)).doubleValue();

        Map<String, Object> result = new HashMap<>(input);
        result.put("orderId", orderId);
        result.put("valid", amount > 0);
        result.put("tier", amount >= 1000 ? "HIGH" : "STANDARD");
        return result;
    }
}