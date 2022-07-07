package com.github.mathews.credential.executor;

import com.github.mathews.credential.StorageEntity;
import org.jetbrains.annotations.NotNull;

/**
 * @author github.com/Mboscolo1
 */
@FunctionalInterface
public interface StorageExecutor {
    void apply(@NotNull StorageEntity storageEntity);
}