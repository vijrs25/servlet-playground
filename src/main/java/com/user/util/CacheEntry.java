package com.user.util;

public class CacheEntry<T> {
	private T value;
	private long expiryTime;

	public CacheEntry(T value, long expiryTime) {
		this.value = value;
		this.expiryTime = expiryTime;
	}

	public T getValue() {
		return value;
	}

	public long getExpiryTime() {
		return expiryTime;
	}

	public boolean isExpired() {
		return System.currentTimeMillis() > expiryTime;
	}
}
