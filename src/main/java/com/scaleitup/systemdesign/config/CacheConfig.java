package com.scaleitup.systemdesign.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.scaleitup.systemdesign.dto.TopicResponse;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;

import java.time.Duration;
import java.util.List;

@Configuration
public class CacheConfig {

    @Bean
    public CacheManager cacheManager(RedisConnectionFactory connectionFactory) {
        RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(15))
                .serializeValuesWith(
                        RedisSerializationContext.SerializationPair.fromSerializer(valueSerializer()))
                .disableCachingNullValues()
                .prefixCacheNameWith("sysdesign:");

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(config)
                .build();
    }

    /**
     * Serializer for cached values, bound to the concrete List&lt;TopicResponse&gt; type.
     *
     * <p>Two details matter here. The {@link JavaTimeModule} is required — without it Jackson
     * cannot write the {@code Instant createdAt} field and every non-empty result set fails
     * to cache. Binding the target type explicitly (rather than relying on default typing)
     * is what makes reads work: the cached value comes from {@code Stream.toList()}, whose
     * implementation class is final, so polymorphic type ids are never written for it and a
     * generic serializer has nothing to read back.
     */
    private Jackson2JsonRedisSerializer<Object> valueSerializer() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        return new Jackson2JsonRedisSerializer<>(
                mapper,
                mapper.getTypeFactory().constructCollectionType(List.class, TopicResponse.class));
    }
}
