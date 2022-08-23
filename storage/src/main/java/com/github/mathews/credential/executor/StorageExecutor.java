package com.github.mathews.credential.executor;

import com.github.mathews.credential.StorageEntity;

/**
 * @author github.com/Mboscolo1
 */
@FunctionalInterface
public interface StorageExecutor {
    void apply(StorageEntity storageEntity);
}