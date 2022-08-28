package com.github.mathews;

import com.github.mathews.expression.AnyExpression;
import com.github.mathews.processor.AnnotationProcessor;
import com.github.mathews.processor.DependencyProcessor;
import lombok.Getter;
import lombok.SneakyThrows;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.Statement;

/**
 * @author github.com/Mboscolo1
 */
@Getter
public class DatabaseOrm {

    /*private final Storage storage;*/
    private final Dependency dependency = new Dependency("JSQLParser", "4.4",
        "com.github.jsqlparser", "jsqlparser");

    @SneakyThrows
    public DatabaseOrm(/*@NotNull Storage storage*/) {
        new DependencyProcessor(
            "orm-libs",
            "com.github.jsqlparser:jsqlparser:4.4",
            "org.reflections:reflections:0.9.11",
            "org.apache.commons:commons-lang3:3.0"
        );
        new AnnotationProcessor();

        final Statement parse = CCJSqlParserUtil.parse("SELECT * FROM x;");
        System.out.println(parse);
    }

    public static void main(String[] args) {
        AnyExpression<?> expression = new AnyExpression<>("ovo");
        System.out.println(expression);
    }
}