package data.caching.model;

import lombok.Data;
import java.util.concurrent.TimeUnit;

@Data
public class DataCacheEntry {
    private Object key;
    private Object value;
    private Long ttl;
    private TimeUnit timeUnit = TimeUnit.SECONDS;
}
