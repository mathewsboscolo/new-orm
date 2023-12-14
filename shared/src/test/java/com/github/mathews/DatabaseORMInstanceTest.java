package com.github.mathews;

import com.github.mathews.exception.InvalidKeyTypeException;
import com.github.mathews.exception.InvalidRepositoryException;
import com.github.mathews.processor.AnnotationProcessor;
import com.github.mathews.query.QueryBuilder;
import com.github.mathews.query.QueryType;
import com.github.mathews.subscription.EntitySubscription;
import com.github.mathews.subscription.EntitySubscriptionService;
import org.junit.jupiter.api.*;

import java.util.UUID;

/**
 * @author github.com/mathewsboscolo
 */
public class DatabaseORMInstanceTest {
    private CustomRepository repository;

    private static DatabaseOrm databaseOrm;

    @BeforeAll
    public static void beforeAll() {
        databaseOrm = new DatabaseOrm("dependencies",
            new Storage(null, null));
    }

    @Test
    public void checkAnnotationProcessor() {
        Assertions.assertNotNull(databaseOrm.getAnnotationProcessor());
    }

    @Test
    public void checkReflections() {
        Assertions.assertNotNull(databaseOrm.getAnnotationProcessor().getService());
    }

    @Test
    public void checkRepositories() throws InvalidRepositoryException, InvalidKeyTypeException {
        final AnnotationProcessor annotationProcessor = databaseOrm.getAnnotationProcessor();
        final EntitySubscriptionService service = annotationProcessor.getService();

        final UserTest test = new UserTest(UUID.randomUUID(), "valor2");

        final EntitySubscription subscription = service.findSubscription(test.getClass());
        this.repository = new CustomRepository(subscription);

        repository.insert(test);
        repository.delete(UUID.randomUUID());

        repository.selectAll();
        repository.selectOne(UUID.randomUUID());

        Assertions.assertEquals(repository.getSubscription(), subscription);
    }

    @Test
    public void queryBuilder() {
        System.out.println(new QueryBuilder(QueryType.CREATE_TABLE)
            .table("createTable")
            .columns("coluna1", "coluna2")
            .build());

        System.out.println(new QueryBuilder(QueryType.DELETE)
            .table("deleteTable")
            .where("x", "10")
            .build());

        System.out.println(new QueryBuilder(QueryType.INSERT)
            .table("tabela")
            .columns("coluna1", "coluna2")
            .values("x", "y")
            .build());

        System.out.println(new QueryBuilder(QueryType.SELECT)
            .table("selectTable")
            .limit(5)
            .where("x", "10")
            .build());

        System.out.println(new QueryBuilder(QueryType.UPDATE)
            .table("updateTable")
            .columns("coluna1", "coluna2")
            .where("x", "10")
            .values("x", "20")
            .build());
    }
}