package com.github.mathews.subscription;

import com.github.mathews.annotation.Entity;

import java.util.ArrayList;
import java.util.List;

/**
 * @author github.com/Mboscolo1
 */
public class EntitySubscriptionService implements SubscriptionService<Entity, EntitySubscription> {

    private final List<EntitySubscription> subscriptions = new ArrayList<>();

    @Override
    public boolean subscribe(Entity annotation, Class<?> clazz) {
        final EntitySubscription subscription = readAnnotation(annotation, clazz);
        subscriptions.add(subscription);
        System.out.println("id=" + subscription.getKey().getName() + "/columns=" + subscription.getColumns());

        return false;
    }

    public EntitySubscription findSubscription(Class<?> clazz) {
        return subscriptions.stream()
            .filter(subscription -> subscription.getSubscription().equals(clazz))
            .findFirst()
            .orElse(null);
    }

    public EntitySubscription readAnnotation(Entity entity, Class<?> clazz) {
        return new EntitySubscription(entity.table(), clazz);
    }
}