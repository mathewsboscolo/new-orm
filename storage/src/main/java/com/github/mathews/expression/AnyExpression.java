package com.github.mathews.expression;

import lombok.RequiredArgsConstructor;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.ExpressionVisitor;
import net.sf.jsqlparser.parser.ASTNodeAccessImpl;

import java.util.Optional;

@RequiredArgsConstructor
public class AnyExpression<T> extends ASTNodeAccessImpl implements Expression {

    private final T value;

    @Override
    public void accept(ExpressionVisitor expressionVisitor) {}

    @Override
    public String toString()  {
        if (value == null) return "";
        if (value instanceof String) return "'" + value + "'";

        return value.toString();
    }
}