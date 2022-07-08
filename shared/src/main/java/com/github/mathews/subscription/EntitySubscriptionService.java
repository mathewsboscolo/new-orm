package com.github.mathews.subscription;

import com.github.mathews.annotation.Entity;

/**
 * @author github.com/Mboscolo1
 */
public class EntitySubscriptionService implements SubscriptionService<Entity, EntitySubscription> {

    @Override
    public boolean subscribe(Entity annotation, Class<?> clazz) {
        return false;
    }

    public EntitySubscription readAnnotation(Entity entity, Class<?> clazz) {
        return new EntitySubscription(entity.table(), clazz);
    }
}