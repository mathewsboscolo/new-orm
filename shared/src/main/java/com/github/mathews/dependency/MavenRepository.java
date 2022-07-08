package com.github.mathews.dependency;

import com.github.mathews.dependency.http.HTTPService;
import lombok.Data;

/**
 * @author github.com/Mboscolo1
 */
@Data
public class MavenRepository {

    private final String baseURL;
    private final HTTPService httpService;


}