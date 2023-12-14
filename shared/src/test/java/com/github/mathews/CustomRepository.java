package com.github.mathews;

import com.github.mathews.exception.InvalidRepositoryException;
import com.github.mathews.repository.EntityRepository;
import com.github.mathews.subscription.EntitySubscription;

import java.util.UUID;

/**
 * @author github.com/mathewsboscolo
 */
public class CustomRepository extends EntityRepository<UUID, UserTest> {

    public CustomRepository(EntitySubscription subscription) throws InvalidRepositoryException {
        super(subscription);
    }
}