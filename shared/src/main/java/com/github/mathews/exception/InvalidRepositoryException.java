package com.github.mathews.exception;

import com.github.mathews.repository.EntityRepository;

/**
 * @author github.com/Mboscolo1
 */
public class InvalidRepositoryException extends Exception {

    public InvalidRepositoryException(EntityRepository repository) {
        super("Invalid repository class " + repository.getClass().getCanonicalName());
    }
}