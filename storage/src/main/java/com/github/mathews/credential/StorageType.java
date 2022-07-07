package com.github.mathews.credential;

import com.github.mathews.credential.executor.StorageExecutor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * @author github.com/Mboscolo1
 */

@Getter
@RequiredArgsConstructor
public enum StorageType {

    MYSQL(
        "com.mysql.jdbc.Driver",
        configuration -> format("mysql", configuration)
    ),
    POSTGRESQL(
        "org.postgresql.Driver",
        configuration -> format("postgresql", configuration)
    );

    private final String driverClass;
    private final StorageExecutor storageExecutor;

    private static String format(@NotNull String driver, @NotNull StorageEntity storageEntity) {
        final StorageCredentials credentials = storageEntity.getCredentials();

        return String.format("jdbc:%s::/%s:%d/%s",
            driver, credentials.getHost(),
            credentials.getPort(),
            credentials.getDatabase()
        );
    }
}