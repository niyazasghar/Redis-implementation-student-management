package redis.implementation.demo.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import redis.implementation.demo.entity.Student;

@SpringBootTest
@Disabled  // to disable the test service
public class RedisTest {
    @Autowired
    RedisTemplate redisTemplate;
    Student student = new Student("Niyaz", "niyaz@123", "CSE");
    @Test
     void testRedis(){
        redisTemplate.opsForValue().set("email", "niyaz");
        Object email= redisTemplate.opsForValue().get("email");
        System.out.println(email);
        System.out.println("email is :" + email );
        Object salary= redisTemplate.opsForValue().get("salary");
        System.out.println(salary);
    }
}
