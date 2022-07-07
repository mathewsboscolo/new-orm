package com.github.mathews;

import com.github.mathews.credential.StorageCredentials;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import javax.sql.DataSource;

/**
 * @author github.com/Mboscolo1
 */
@Getter
@RequiredArgsConstructor
public class Storage {
    private final DataSource dataSource;
    private final StorageCredentials credentials;
}