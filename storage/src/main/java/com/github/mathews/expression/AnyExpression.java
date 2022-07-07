package com.github.mathews.expression;

import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.ExpressionVisitor;
import net.sf.jsqlparser.parser.ASTNodeAccessImpl;

import java.util.Optional;

public class AnyExpression extends ASTNodeAccessImpl implements Expression {

    private final Optional<?> value;

    public <V> AnyExpression(V value) {
        this.value = Optional.of(value);
    }

    @Override
    public void accept(ExpressionVisitor expressionVisitor) {}

    @Override
    public String toString()  {
        if (!value.isPresent()) return "";
        if (value.get() instanceof String) return "'" + value.get() + "'";

        return value.get().toString();
    }
}