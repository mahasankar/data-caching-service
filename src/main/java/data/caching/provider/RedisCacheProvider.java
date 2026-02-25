package data.caching.provider;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component("redis")
public class RedisCacheProvider implements DataCacheProvider {

    private final RedisTemplate<Object, Object> redisTemplate;
    
    private static final Logger LOGGER = LoggerFactory.getLogger(RedisCacheProvider.class);

    public RedisCacheProvider(RedisTemplate<Object, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void put(Object key, Object value) {
        redisTemplate.opsForValue().set(key, value);
        
        LOGGER.info("Inserted data into cache for key " + key + "with value " + value);
    }

    @Override
    public void put(Object key, Object value, long ttl, TimeUnit unit) {
    	
    	redisTemplate.opsForValue().set(key, value, ttl, unit);
    	
    	LOGGER.info("Inserted data into cache for key " + key + "with value " + value + " and ttl of " + ttl + " " + unit);
    }

    @Override
    public Object get(Object key) {
        return redisTemplate.opsForValue().get(key);
    }

    @Override
    public void delete(Object key) {
        redisTemplate.delete(key);
    }
}
