package com.github.mathews.dependency.http;

import com.github.mathews.helper.URLs;
import lombok.Data;

import java.io.InputStream;
import java.net.URL;

/**
 * @author github.com/Mboscolo1
 */
@Data
public class HTTPService {
    private static final String USER_AGENT_FORMAT = "SQL_ORM/%s; Project:%s";

    private final String userAgent;
    private final HTTPCache httpCache;

    public InputStream read(URL url, URLType type) {
        return URLs.read(url, userAgent);
    }
}