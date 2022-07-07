package com.github.mathews.adapter;

import com.github.mathews.query.QueryBuilder;
import lombok.RequiredArgsConstructor;
import net.sf.jsqlparser.statement.select.PlainSelect;
import net.sf.jsqlparser.statement.select.SelectVisitorAdapter;

@RequiredArgsConstructor
public class SelectAdapter extends SelectVisitorAdapter {

    private final QueryBuilder builder;

    @Override
    public void visit(PlainSelect plainSelect) {
        plainSelect.setWhere(builder.getWhereExpression());
    }
}
