package com.github.mathews.adapter;

import lombok.RequiredArgsConstructor;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.operators.relational.ExpressionList;
import net.sf.jsqlparser.expression.operators.relational.ItemsListVisitorAdapter;

import java.util.List;

@RequiredArgsConstructor
public class ExpressionAdapter extends ItemsListVisitorAdapter {

    private final List<Expression> expressions;

    @Override
    public void visit(ExpressionList expressionList) {
        expressionList.addExpressions(expressions);
    }
}
