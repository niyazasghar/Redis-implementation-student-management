package redis.implementation.demo.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisService {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    // RedisTemplate to interact with Redis; here both key and value are stored as String

    private final ObjectMapper mapper = new ObjectMapper();
    // ObjectMapper converts Java objects <-> JSON strings

    public <T> T get(String key, Class<T> clazz) {
        try {
            String json = redisTemplate.opsForValue().get(key);
            // Read the JSON string from Redis for the given key

            if (json == null) return null;
            // If key not present in Redis, return null (cache miss)

            return mapper.readValue(json, clazz);
            // Convert JSON string back into the required Java type (T)
        } catch (Exception e) {
            return null;
            // On any error (bad JSON, etc.), treat it like cache miss
        }
    }

    public void set(String key, Object value, long ttlSeconds) {
        try {
            String json = mapper.writeValueAsString(value);
            // Convert the Java object to JSON string before saving in Redis

            redisTemplate.opsForValue()
                    .set(key, json, ttlSeconds, TimeUnit.SECONDS);
            // Store JSON in Redis with a TTL (expiry time) in seconds
        } catch (Exception e) {
            e.printStackTrace();
            // Log the exception so we know if cache writing fails
        }
    }
}
