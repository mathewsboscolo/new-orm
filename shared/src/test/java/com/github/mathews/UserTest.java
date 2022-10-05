package com.github.mathews;

import com.github.mathews.annotation.Column;
import com.github.mathews.annotation.Entity;
import com.github.mathews.annotation.Id;

/**
 * @author github.com/Mboscolo1
 */
@Entity(table = "tabela")
public class UserTest {

    @Id(name = "coluna_id")
    private final long id;

    @Column(name = "username", value = "VARCHAR(32)")
    private final String name;

    public UserTest(long id, String name) {
        this.id = id;
        this.name = name;
    }
}