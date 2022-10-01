package com.github.mathews;

import com.github.mathews.annotation.Column;
import com.github.mathews.annotation.Entity;
import com.github.mathews.annotation.Id;
import lombok.RequiredArgsConstructor;

/**
 * @author github.com/Mboscolo1
 */
@Entity(table = "a")
@RequiredArgsConstructor
public class Test {

    @Id
    @Column(name = "z")
    private final long id;

    @Column(name = "c")
    private final String c;
}