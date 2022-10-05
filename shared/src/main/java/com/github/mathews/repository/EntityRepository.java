package com.github.mathews.repository;

import com.github.mathews.annotation.Column;
import com.github.mathews.exception.InvalidKeyTypeException;
import com.github.mathews.exception.InvalidRepositoryException;
import com.github.mathews.query.QueryBuilder;
import com.github.mathews.query.QueryType;
import com.github.mathews.subscription.EntitySubscription;
import lombok.Getter;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
        for (Field field : subscription.getFields()) System.out.println(subscription.getValue(value, field));
    }

    public void delete(K key) throws InvalidKeyTypeException {
        if (isKeyTypeAssignedValid(keyType, subscription)) throw new InvalidKeyTypeException(key, this);
    }
}