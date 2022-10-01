package com.github.mathews;

import com.github.mathews.processor.AnnotationProcessor;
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
}