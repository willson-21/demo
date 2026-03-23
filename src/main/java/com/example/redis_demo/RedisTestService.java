package com.example.redis_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisTestService {
	 @Autowired
	    private StringRedisTemplate redisTemplate;

	    public void testRedis() {
	        redisTemplate.opsForValue().set("testKey", "hello");
	        String value = redisTemplate.opsForValue().get("testKey");
	        System.out.println("Redis test value: " + value);
	    }
	}
