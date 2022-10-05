package com.github.mathews;

import com.github.mathews.exception.InvalidRepositoryException;
import com.github.mathews.repository.EntityRepository;
import com.github.mathews.subscription.EntitySubscription;

/**
 * @author github.com/Mboscolo1
 */
public class CustomRepository extends EntityRepository<Long, UserTest> {

    public CustomRepository(EntitySubscription subscription) throws InvalidRepositoryException {
        super(subscription);
    }
}