package com.github.mathews.exception;

import com.github.mathews.repository.EntityRepository;

import java.lang.reflect.Field;

/**
 * @author github.com/Mboscolo1
 */
public class InvalidKeyTypeException extends Exception {

    public <T> InvalidKeyTypeException(T value, EntityRepository<T, ?> repository) {
        super("Invalid key type on " + value + " to " + repository.getClass().getCanonicalName());
    }
}
