package com.github.mathews.expression;

import net.sf.jsqlparser.expression.BinaryExpression;
import net.sf.jsqlparser.expression.ExpressionVisitor;

/**
 * @author github.com/Mboscolo1
 */
public class SelectExpression extends BinaryExpression {

    @Override
    public String getStringExpression() {
        return "=";
    }

    @Override
    public void accept(ExpressionVisitor expressionVisitor) {}
}