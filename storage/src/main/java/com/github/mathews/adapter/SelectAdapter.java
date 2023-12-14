package com.github.mathews.adapter;

import com.github.mathews.query.QueryBuilder;
import lombok.RequiredArgsConstructor;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.LongValue;
import net.sf.jsqlparser.expression.StringValue;
import net.sf.jsqlparser.statement.select.*;

@RequiredArgsConstructor
public class SelectAdapter extends SelectVisitorAdapter {

    private final QueryBuilder builder;

    @Override
    public void visit(PlainSelect plainSelect) {
        if (builder.getLimit() > 0) plainSelect.setLimit(new Limit().withOffset(new LongValue(builder.getLimit())));
        plainSelect.setWhere(builder.getWhereExpression());
    }
}
