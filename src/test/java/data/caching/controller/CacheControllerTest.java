package data.caching.controller;

import data.caching.model.DataCacheEntry;

import data.caching.service.DataCacheService;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DataCacheController.class)
public class CacheControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DataCacheService cacheService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testSetCache() throws Exception {
        DataCacheEntry entry = new DataCacheEntry();
        entry.setKey("key1");
        entry.setValue("value1");

        mockMvc.perform(post("/data-caching-service/v1/cache/set")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(entry)))
                .andExpect(status().isOk());
    }

    @Test
    void testSetCacheWithTtl() throws Exception {
        DataCacheEntry entry = new DataCacheEntry();
        entry.setKey("key1");
        entry.setValue("value1");
        entry.setTtl(60L);

        mockMvc.perform(post("/data-caching-service/v1/cache/set")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(entry)))
                .andExpect(status().isOk());
    }

    @Test
    void testRetrieveCache() throws Exception {
        when(cacheService.get(any())).thenReturn("value1");
        
        DataCacheEntry entry = new DataCacheEntry();
        entry.setKey("key1");
        
        mockMvc.perform(post("/data-caching-service/v1/cache/retrieve")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(entry)))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteCache() throws Exception {
    	
    	DataCacheEntry entry = new DataCacheEntry();
        entry.setKey("key1");
        
        mockMvc.perform(post("/data-caching-service/v1/cache/remove")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(entry)))
                .andExpect(status().isOk());
    }
}
