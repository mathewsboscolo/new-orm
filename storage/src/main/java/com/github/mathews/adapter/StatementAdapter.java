package com.github.mathews.adapter;

import com.github.mathews.query.QueryBuilder;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import net.sf.jsqlparser.expression.operators.relational.ExpressionList;
import net.sf.jsqlparser.statement.StatementVisitorAdapter;
import net.sf.jsqlparser.statement.create.table.CreateTable;
import net.sf.jsqlparser.statement.delete.Delete;
import net.sf.jsqlparser.statement.insert.Insert;
import net.sf.jsqlparser.statement.replace.Replace;
import net.sf.jsqlparser.statement.select.Select;
import net.sf.jsqlparser.util.SelectUtils;

@RequiredArgsConstructor
public class StatementAdapter extends StatementVisitorAdapter {

    private final QueryBuilder queryBuilder;

    @Override
    public void visit(Insert insert) {
        /*insert.addColumns(queryBuilder.getColumns());*/
        insert.setTable(queryBuilder.getTable());

        final ExpressionList list = new ExpressionList();
        /*list.addExpressions(queryBuilder.getExpressions());*/

        insert.setItemsList(list);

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
}