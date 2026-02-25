package data.caching.service;

import data.caching.provider.DataCacheProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.concurrent.TimeUnit;

@Service
public class DataCacheService {

    private final ApplicationContext context;
    
    @Value("${cache.provider.type:redis}")
    private String providerType;

    private DataCacheProvider provider;

    public DataCacheService(ApplicationContext context) {
        this.context = context;
    }

    @PostConstruct
    public void init() {
        this.provider = context.getBean(providerType, DataCacheProvider.class);
    }

    public void set(Object key, Object value) {
        provider.put(key, value);
    }

    public void setWithTtl(Object key, Object value, long ttl, TimeUnit unit) {
        provider.put(key, value, ttl, unit);
    }

    public Object get(Object key) {
        return provider.get(key);
    }

    public void delete(Object key) {
        provider.delete(key);
    }
}
