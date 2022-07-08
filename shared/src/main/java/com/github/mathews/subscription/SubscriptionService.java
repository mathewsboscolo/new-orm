package com.github.mathews.subscription;

import java.lang.annotation.Annotation;

/**
 * @author github.com/Mboscolo1
 */
public interface SubscriptionService<T extends Annotation, V> {
    boolean subscribe(T annotation, Class<?> clazz);

    V readAnnotation(T annotation, Class<?> clazz);
}