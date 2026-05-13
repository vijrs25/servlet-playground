package com.user.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CacheService<T> {
    private final ConcurrentHashMap<String, CacheEntry<T>> cache = new ConcurrentHashMap<>();

    public void put(String key, T value, long ttlMillis) {
        long expiryTime = System.currentTimeMillis() + ttlMillis;
        cache.put(key, new CacheEntry<>(value, expiryTime));
    }

    public T get(String key) {
        CacheEntry<T> entry = cache.get(key);

        if (entry == null) {
            System.out.println("Cache MISS for key: " + key);
            return null;
        }

        if (entry.isExpired()) {
            cache.remove(key);
            System.out.println("Cache EXPIRED for key: " + key);
            return null;
        }

        System.out.println("Cache HIT for key: " + key);
        return entry.getValue();
    }

    public void remove(String key) {
        cache.remove(key);
    }

    public void clear() {
        cache.clear();
    }

    public boolean contains(String key) {
        return get(key) != null;
    }

    public int size() {
        return cache.size();
    }
    
    public void listAllEnteries() {
    	 for (Map.Entry<String, CacheEntry<T>> entry : cache.entrySet()) {
             String key = entry.getKey();
             CacheEntry<T> cacheEntry = entry.getValue();

             System.out.println("Key: " + key);
             System.out.println("Value: " + cacheEntry.getValue());
             System.out.println("Expiry Time: " + cacheEntry.getExpiryTime());
             System.out.println("----------------------");
         }
    		
    }
}
