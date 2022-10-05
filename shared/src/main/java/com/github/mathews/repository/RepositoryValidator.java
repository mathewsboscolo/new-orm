package com.github.mathews.repository;

import com.github.mathews.annotation.Entity;
import com.github.mathews.subscription.EntitySubscription;

/**
 * @author github.com/Mboscolo1
 */
public interface RepositoryValidator {

    /*
        tem que transformar a maioria disso aqui em exception
     */

    default boolean validateEntity(Class<?> clazz) {
        return clazz.isAnnotationPresent(Entity.class);
    }

    default boolean validateSubscription(EntitySubscription subscription, Class<?> clazz) {
        return subscription.getSubscription().equals(clazz);
    }

    default boolean isRepositoryValid(EntitySubscription subscription, Class<?> clazz) {
        return validateEntity(clazz) && validateSubscription(subscription, clazz);
    }

    default boolean isKeyTypeAssignedValid(Class<?> clazz, EntitySubscription subscription) {
        return clazz.equals(subscription.getKey().getDeclaringClass());
    }
}