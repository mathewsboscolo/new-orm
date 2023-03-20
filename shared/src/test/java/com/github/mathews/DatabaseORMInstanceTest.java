package com.github.mathews;

import com.github.mathews.exception.InvalidKeyTypeException;
import com.github.mathews.exception.InvalidRepositoryException;
import com.github.mathews.processor.AnnotationProcessor;
import com.github.mathews.query.QueryBuilder;
import com.github.mathews.query.QueryType;
import com.github.mathews.subscription.EntitySubscription;
import com.github.mathews.subscription.EntitySubscriptionService;
import org.junit.jupiter.api.*;

/**
 * @author github.com/Mboscolo1
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DatabaseORMInstanceTest {
  private CustomRepository repository;

  private static DatabaseOrm databaseOrm;

  @BeforeAll
  public static void init() {
    databaseOrm = new DatabaseOrm("dependencies", new Storage(null, null));
  }

  @Test
  @Order(1)
  public void checkAnnotationProcessor() {
    Assertions.assertNotNull(databaseOrm.getAnnotationProcessor());
  }

  @Test()
  @Order(2)
  public void checkReflections() {
    Assertions.assertNotNull(databaseOrm.getAnnotationProcessor().getService());
  }

  @Test
  @Order(3)
  public void checkRepositories() throws InvalidRepositoryException, InvalidKeyTypeException {
    final AnnotationProcessor annotationProcessor = databaseOrm.getAnnotationProcessor();
    final EntitySubscriptionService service = annotationProcessor.getService();

    final UserTest test = new UserTest(1, "valor2");
    final EntitySubscription subscription = service.findSubscription(test.getClass());

    this.repository = new CustomRepository(subscription);
    repository.insert(test);
    repository.delete(3L);

    Assertions.assertEquals(repository.getSubscription(), subscription);
  }

  @Test
  @Order(4)
  public void queryBuilder() {
    final String insert = new QueryBuilder(QueryType.INSERT).table("tabela").columns("coluna1", "coluna2").build();
    System.out.println(insert);

    System.out.println(new QueryBuilder(QueryType.SELECT)
          .table("selectTable")
          .withList("valor1", "valor2")
          .limit(5)
          .where("x", "10")
          .build());
  }
}