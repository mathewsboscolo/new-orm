package com.github.mathews.credential;

import lombok.Data;

/**
 * @author github.com/Mboscolo1
 */
@Data
public class StorageCredentials {

    private final String host, database;
    private final String username, password;

    private final StorageType storageType;

    private final int port;
}