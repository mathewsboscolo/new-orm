package com.github.mathews.subscription;

import lombok.Data;

import java.lang.reflect.Field;

/**
 * @author github.com/Mboscolo1
 */
@Data
public class EntitySubscription {

    private final Field[] fields;
    private final String name, table;

    private final Class<?> subscription;

    public EntitySubscription(String table, Class<?> subscription) {
        this.table = table;

        this.subscription = subscription;
        this.fields = subscription.getFields();

        this.name = subscription.getCanonicalName();
    }
}