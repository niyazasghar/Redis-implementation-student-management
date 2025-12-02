package redis.implementation.demo.config; // Defines the package for this configuration class.


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration // Marks this class as a Spring configuration class, meaning it can define beans.
public class RedisConfig {

    /**
     * Defines a Spring bean for RedisTemplate, configured to work with String keys and values.
     *
     * @param factory The RedisConnectionFactory, automatically injected by Spring,
     *                used to establish connections to the Redis server.
     * @return A configured RedisTemplate instance.
     */
    @Bean
    public RedisTemplate<String, String> redisTemplate(RedisConnectionFactory factory) {

        RedisTemplate<String, String> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);

        // Configure serializers for keys and values to use StringRedisSerializer.
        // This ensures that keys and values are stored and retrieved as plain strings in Redis,
        // which is often desirable for human-readable keys and simple string values.
        StringRedisSerializer serializer = new StringRedisSerializer(); // Creates an instance of StringRedisSerializer.

        template.setKeySerializer(serializer); // Sets the serializer for Redis keys to StringRedisSerializer.
        template.setValueSerializer(serializer); // Sets the serializer for Redis values to StringRedisSerializer.

        template.afterPropertiesSet(); // Performs any necessary post-initialization setup for the RedisTemplate.
        return template; // Returns the fully configured RedisTemplate bean.
    }
}