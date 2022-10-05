package com.github.mathews;

import com.github.mathews.exception.InvalidRepositoryException;
import com.github.mathews.processor.AnnotationProcessor;
import com.github.mathews.subscription.EntitySubscription;
import com.github.mathews.subscription.EntitySubscriptionService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * @author github.com/Mboscolo1
 */
public class DatabaseORMInstanceTest {
    private static DatabaseOrm databaseOrm;

    @BeforeAll
    public static void init() {
        databaseOrm = new DatabaseOrm(
            "dependencies", new Storage(null, null)
        );
    }

    @Test
    public void checkAnnotationProcessor() {
        Assertions.assertNotNull(databaseOrm.getAnnotationProcessor());
    }

    @Test
    public void checkReflections() {
        final AnnotationProcessor annotationProcessor = databaseOrm.getAnnotationProcessor();
        final EntitySubscriptionService service = annotationProcessor.getService();

        Assertions.assertNotNull(service);
    }

    @Test
    public void checkRepositories() throws InvalidRepositoryException {
        final AnnotationProcessor annotationProcessor = databaseOrm.getAnnotationProcessor();
        final EntitySubscriptionService service = annotationProcessor.getService();

        final UserTest test = new UserTest(3, "teste");
        final EntitySubscription subscription = service.findSubscription(test.getClass());

        final CustomRepository customRepository = new CustomRepository(subscription);
        customRepository.insert(test);

        Assertions.assertEquals(customRepository.getSubscription(), subscription);
    }
}