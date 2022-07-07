package com.github.mathews.credential;

import lombok.Data;

import javax.sql.DataSource;

/**
 * @author github.com/Mboscolo1
 */
@Data
public class StorageEntity {
    private final DataSource dataSource;
    private final StorageCredentials credentials;
}