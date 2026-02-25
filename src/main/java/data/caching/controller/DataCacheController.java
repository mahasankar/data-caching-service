package data.caching.controller;

import data.caching.model.DataCacheEntry;
import data.caching.model.DataCacheFetch;
import data.caching.model.DataCacheRemove;
import data.caching.service.DataCacheService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/data-caching-service/v1/cache")
public class DataCacheController 
{
    private final DataCacheService cacheService;
    
    private static final Logger LOGGER = LoggerFactory.getLogger(DataCacheController.class);

    public DataCacheController(DataCacheService cacheService) {
        this.cacheService = cacheService;
    }

    @PostMapping("/set")
    public ResponseEntity<String> set(@RequestBody DataCacheEntry entry) {
        if (entry.getTtl() != null) {
        	
        	cacheService.setWithTtl(entry.getKey(), entry.getValue(), entry.getTtl(), entry.getTimeUnit());
        } else {
        	
            cacheService.set(entry.getKey(), entry.getValue());
        }
        
        return ResponseEntity.ok("Success");
    }

    @PostMapping("/retrieve")
    public ResponseEntity<Object> get(@RequestBody DataCacheFetch entry) {
        Object value = cacheService.get(entry.getKey());
        
        return value != null ? ResponseEntity.ok(value) : ResponseEntity.notFound().build();
    }

    @PostMapping("/remove")
    public ResponseEntity<Object> delete(@RequestBody DataCacheRemove entry) {
    	
    	if (entry.getKey() != null) {
    		cacheService.delete(entry.getKey());
    		
    		return ResponseEntity.ok("Deleted");
    	}
        
    	return ResponseEntity.badRequest().body("");
    }
}