package com.github.mathews.subscription;

import com.github.mathews.annotation.Entity;

import java.util.Arrays;

/**
 * @author github.com/Mboscolo1
 */
public class EntitySubscriptionService implements SubscriptionService<Entity, EntitySubscription> {

    @Override
    public boolean subscribe(Entity annotation, Class<?> clazz) {
        final EntitySubscription subscription = readAnnotation(annotation, clazz);
        System.out.println(subscription.getColumns());

        return false;
    }

    public EntitySubscription readAnnotation(Entity entity, Class<?> clazz) {
        return new EntitySubscription(entity.table(), clazz);
    }
}