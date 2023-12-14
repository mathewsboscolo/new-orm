package com.github.mathews;

import com.github.mathews.annotation.Column;
import com.github.mathews.annotation.Entity;
import com.github.mathews.annotation.Id;

import java.util.UUID;

/**
 * @author github.com/mathewsboscolo
 */
@Entity(table = "tabela")
public class UserTest {

    @Id(name = "coluna_id")
    private final UUID id;

    @Column(name = "username", value = "VARCHAR(32)")
    private final String name;

    public UserTest(UUID id, String name) {
        this.id = id;
        this.name = name;
    }
}