package com.github.mathews;

import com.github.mathews.processor.AnnotationProcessor;
import com.github.mathews.processor.DependencyProcessor;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

/**
 * @author github.com/Mboscolo1
 */
@Getter
public class DatabaseOrm {

    private final Storage storage;

    public DatabaseOrm(@NotNull Storage storage) {
        new DependencyProcessor(
            "com.github.jsqlparser:jsqlparser:4.4",
            "org.reflections:reflections:0.9.11",
            "org.apache.commons:commons-lang3:3.0"
        );

        new AnnotationProcessor();

        this.storage = storage;
    }
}