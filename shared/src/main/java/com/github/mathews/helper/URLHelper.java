package com.github.mathews.helper;

import lombok.Getter;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Getter
public class URLHelper {
    private static final List<String> REPOSITORIES = new ArrayList<>();

    public void addRepositories(String... repositories) {
        for (String repository : repositories) REPOSITORIES.add(repository);
    }

    private void pullStream(InputStream inputStream, String url) {
    }
}
