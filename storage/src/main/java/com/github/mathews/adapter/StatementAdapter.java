package com.github.mathews.adapter;

import com.github.mathews.QueryBuilderParser;
import com.github.mathews.query.QueryBuilder;
import lombok.SneakyThrows;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.StringValue;
import net.sf.jsqlparser.expression.operators.relational.ExpressionList;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.statement.StatementVisitorAdapter;
import net.sf.jsqlparser.statement.create.table.CreateTable;
import net.sf.jsqlparser.statement.delete.Delete;
import net.sf.jsqlparser.statement.insert.Insert;
import net.sf.jsqlparser.statement.replace.Replace;
import net.sf.jsqlparser.statement.select.Select;
import net.sf.jsqlparser.statement.update.Update;
import net.sf.jsqlparser.statement.update.UpdateSet;
import net.sf.jsqlparser.util.SelectUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StatementAdapter extends StatementVisitorAdapter {

    private final QueryBuilder queryBuilder;
    private final QueryBuilderParser parser;

    public StatementAdapter(QueryBuilder queryBuilder) {
        this.queryBuilder = queryBuilder;
        this.parser = new QueryBuilderParser(queryBuilder);
    }

    @Override
    public void visit(Insert insert) {
        insert.addColumns( parser.getColumns());
        insert.setTable(queryBuilder.getTable());

        final ExpressionList expressionList = new ExpressionList();
        expressionList.addExpressions(Arrays.stream(queryBuilder.getValues())
                .map(StringValue::new)
                .toArray(StringValue[]::new));

        insert.setItemsList(expressionList);

        queryBuilder.setQuery(insert.toString());
    }

    @Override
    @SneakyThrows
    public void visit(Select select) {
        final Select buildSelect = SelectUtils.buildSelectFromTable(queryBuilder.getTable());
        buildSelect.getSelectBody().accept(new SelectAdapter(queryBuilder));

        queryBuilder.setQuery(buildSelect.toString());
    }

    @Override
    public void visit(CreateTable createTable) {
        createTable.setTable(queryBuilder.getTable());
        createTable.setColumns(Arrays.asList(queryBuilder.getColumns()));
        /*createTable.setColumnDefinitions(queryBuilder.getColumnDefinitions());*/

        queryBuilder.setQuery(createTable.toString());
    }

    @Override
    public void visit(Delete delete) {
        delete.setWhere(queryBuilder.getWhereExpression());
        delete.setTable(queryBuilder.getTable());

        queryBuilder.setQuery(delete.toString());
    }

    @Override
    public void visit(Replace replace) {
        replace.setItemsList(new ExpressionList());

        /*final ExpressionAdapter itemsListVisitor = new ExpressionAdapter(queryBuilder);
        replace.getItemsList().accept(itemsListVisitor);*/
    }

    @Override
    public void visit(Update update) {
        update.setTable(queryBuilder.getTable());
        update.setWhere(queryBuilder.getWhereExpression());

        final String[] values = queryBuilder.getValues();
        final String[] columns = queryBuilder.getColumns();

        for (String column : columns) {
            for (String value : values) {
                update.addUpdateSet(new UpdateSet(new Column(column), new StringValue(value)));
            }
        }

        queryBuilder.setQuery(update.toString());
    }
}