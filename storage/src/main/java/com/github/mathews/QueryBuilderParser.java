package com.github.mathews;

import com.github.mathews.query.QueryBuilder;
import lombok.RequiredArgsConstructor;
import net.sf.jsqlparser.schema.Column;

import java.util.Arrays;

@RequiredArgsConstructor
public final class QueryBuilderParser {

    private final QueryBuilder queryBuilder;

    public Column[] getColumns() {
        return Arrays.stream(queryBuilder.getColumns())
                .map(Column::new)
                .toArray(Column[]::new);
    }
}
