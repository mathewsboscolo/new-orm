package com.github.mathews.query;

import com.github.mathews.adapter.StatementAdapter;
import com.github.mathews.expression.AnyExpression;
import com.github.mathews.expression.SelectExpression;
import lombok.Getter;
import lombok.Setter;
import net.sf.jsqlparser.expression.BinaryExpression;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.schema.Table;
import net.sf.jsqlparser.statement.Statement;

/**
 * @author github.com/Mboscolo1
 */
@Getter
@Setter
public class QueryBuilder {
    private final QueryType queryType;

    private Table table;

    private String query;
    private String[] columns, withList;

    private int limit;

    private Statement statement;
    private BinaryExpression whereExpression;

    public QueryBuilder(QueryType queryType) {
        this.queryType = queryType;
    }

    public QueryBuilder table(String table) {
        this.table = new Table(table);
        return this;
    }

    public QueryBuilder columns(String... columns) {
        this.columns = columns;
        return this;
    }

    public QueryBuilder withList(String... values) {
        if (this.queryType != QueryType.SELECT) return this;

        this.withList = values;
        return this;
    }

    public QueryBuilder limit(int limit) {
        if (this.queryType != QueryType.SELECT) return this;

        this.limit = limit;
        return this;
    }

    public QueryBuilder where(String leftValue, Object rightValue) {
        if (this.queryType != QueryType.SELECT && this.queryType != QueryType.DELETE) return this;

        final SelectExpression selectExpression = new SelectExpression();
        selectExpression.setLeftExpression(new Column(leftValue));
        selectExpression.setRightExpression(new AnyExpression<>(rightValue));

        this.whereExpression = selectExpression;
        return this;
    }

    public String build() {
        final Class<? extends Statement> queryClass = queryType.getQueryClass();
        try {
            this.statement = queryClass.newInstance();
        } catch (IllegalAccessException | InstantiationException exception) {
            exception.printStackTrace();
        }
        statement.accept(new StatementAdapter(this));
        return query + ";";
    }
}
