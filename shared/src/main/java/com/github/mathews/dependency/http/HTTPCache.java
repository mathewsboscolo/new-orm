package com.github.mathews.dependency.http;

import com.github.mathews.helper.URLs;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;

import java.net.URL;

/**
 * @author github.com/Mboscolo1
 */
public class HTTPCache {
    private final String userAgent;
    private final LoadingCache<URL, byte[]> urlCache;

    public HTTPCache(String userAgent) {
        this.userAgent = userAgent;
        this.urlCache = CacheBuilder.newBuilder().weakValues().build(
            CacheLoader.from($ -> URLs.getBytes($, userAgent))
        );

    }
}