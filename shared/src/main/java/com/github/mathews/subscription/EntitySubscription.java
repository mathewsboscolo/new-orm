package com.github.mathews.subscription;

import com.github.mathews.annotation.Column;
import com.github.mathews.annotation.Id;
import lombok.Data;
import lombok.SneakyThrows;
import org.apache.commons.lang3.reflect.FieldUtils;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * @author github.com/Mboscolo1
 */
@Data
public class EntitySubscription {

    private final Field key;

    private final String name, table;
    private final Class<?> subscription;

    private final Collection<Field> fields;
    private final Collection<Column> columns;

    public EntitySubscription(String table, Class<?> subscription) {
        this.table = table;
        this.subscription = subscription;

        this.key = Arrays.stream(subscription.getDeclaredFields())
            .filter(field -> field.isAnnotationPresent(Id.class))
            .findFirst()
            .orElse(null);

        this.fields = Arrays.stream(subscription.getDeclaredFields())
            .filter(field -> field.getAnnotations().length != 0)
            .collect(Collectors.toList());

        this.columns = fields.stream()
            .filter(field -> field.isAnnotationPresent(Column.class))
            .map(field -> field.getAnnotation(Column.class))
            .collect(Collectors.toList());

        this.name = subscription.getCanonicalName();
    }

    @SneakyThrows
    public Object getValue(Object clazz, Field field) {
        return FieldUtils.readDeclaredField(clazz, field.getName(), true);
    }

    public String[] getColumnsAsString() {
        return columns.stream()
            .map(Column::name)
            .toArray(String[]::new);
    }

    public String[] getValuesAsString(Object clazz) {
        return fields.stream()
            .map(field -> getValue(clazz, field).toString())
            .toArray(String[]::new);
    }
}