package data.caching.provider;

import java.util.concurrent.TimeUnit;

public interface DataCacheProvider {
    void put(Object key, Object value);
    void put(Object key, Object value, long ttl, TimeUnit unit);
    Object get(Object key);
    void delete(Object key);
}
