package com.github.mathews.repository;

import com.github.mathews.exception.InvalidKeyTypeException;
import com.github.mathews.exception.InvalidRepositoryException;
import com.github.mathews.query.QueryBuilder;
import com.github.mathews.query.QueryType;
import com.github.mathews.subscription.EntitySubscription;
import lombok.Getter;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.Collection;
import java.util.Collections;

/**
 * @author github.com/Mboscolo1
 */
@Getter
public abstract class EntityRepository<K, T> implements RepositoryValidator {

    private final Class<K> keyType;
    private final Class<T> entityClass;

    private final EntitySubscription subscription;

    public EntityRepository(EntitySubscription subscription) throws InvalidRepositoryException {
        final ParameterizedType genericSuperclass = (ParameterizedType) getClass().getGenericSuperclass();

        this.keyType = (Class<K>) genericSuperclass.getActualTypeArguments()[0];
        this.entityClass = (Class<T>) genericSuperclass.getActualTypeArguments()[1];

        if (!isRepositoryValid(subscription, entityClass)) throw new InvalidRepositoryException(this);
        this.subscription = subscription;
    }

    public void insert(T value) {
        String build = null;
        for (Field field : subscription.getFields()) {
            build = new QueryBuilder(QueryType.INSERT)
                .table(subscription.getTable())
                .columns(subscription.getColumnsAsString())
                .values(String.valueOf(subscription.getValue(value, field)))
                .build();

        }
        System.out.println(build);
    }

    public void delete(K key) throws InvalidKeyTypeException {
        if (isKeyTypeAssignedValid(keyType, subscription)) throw new InvalidKeyTypeException(key, this);

        final String build = new QueryBuilder(QueryType.DELETE)
            .table(subscription.getTable())
            .where(subscription.getKey().getName(), String.valueOf(key))
            .build();

        System.out.println(build);
    }

    public Collection<T> selectAll() {
        final String build = new QueryBuilder(QueryType.SELECT)
            .table(subscription.getTable())
            .columns(subscription.getColumnsAsString())
            .build();
        System.out.println(build);
        return Collections.emptyList();
    }

    public T selectOne(K key) throws InvalidKeyTypeException {
        if (isKeyTypeAssignedValid(keyType, subscription)) throw new InvalidKeyTypeException(key, this);

        final String build = new QueryBuilder(QueryType.SELECT)
            .table(subscription.getTable())
            .columns(subscription.getColumnsAsString())
            .where(subscription.getKey().getName(), String.valueOf(key))
            .build();

        System.out.println(build);
        return null;
    }
}