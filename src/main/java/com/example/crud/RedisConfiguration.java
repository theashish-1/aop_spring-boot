package com.example.crud;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.repository.configuration.EnableRedisRepositories;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
//@EnableRedisRepositories
public class RedisConfiguration {

    @Bean
    public JedisConnectionFactory connectionFactory(){
        RedisStandaloneConfiguration configuration = new RedisStandaloneConfiguration();
        configuration.setHostName("localhost");
        configuration.setPort(6370);

        return new JedisConnectionFactory(configuration);
    }

    @Bean
    public RedisTemplate<String,Object> template(){
        RedisTemplate<String,Object> template = new RedisTemplate<>();
        //jedisConnectionFactory() creates a connection to Redis using
        //host
        //port
        template.setConnectionFactory(connectionFactory());   //connecting redis/redis template using jedis

        //Redis stores data as bytes, not Java objects.
        //So we must tell Spring:
        // How to convert keys to bytes
        template.setKeySerializer(new StringRedisSerializer());

        //below code
        //This tells Spring:
        // Convert values to String before storing in Redis.
        template.setValueSerializer(new StringRedisSerializer());
        return template;

    }

}
