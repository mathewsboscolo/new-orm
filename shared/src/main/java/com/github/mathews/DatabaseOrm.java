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
    private final AnnotationProcessor annotationProcessor;

    public DatabaseOrm(@NotNull String dependencyFolder, @NotNull Storage storage) {
        new DependencyProcessor(dependencyFolder,
            "JSQLParser:com.github.jsqlparser:jsqlparser:4.4",
            "Reflections:org.reflections:reflections:0.9.11",
            "ApacheIO:org.apache.commons:commons-lang3:3.0",
            "Guava:com.google.guava:guava:30.0-android",
            "Javassist:org.javassist:javassist:3.29.2-GA"
        ).download().whenComplete(($, throwable) -> {
            if (throwable != null) throwable.printStackTrace();
            else System.out.println("Downloaded dependencies");
        }).thenRun(() -> {
            new DependencyProcessor(dependencyFolder).applyClassloader();
            System.out.println("Applied classloader");
        });

        this.annotationProcessor = new AnnotationProcessor();
        this.storage = storage;
    }

    public static void main(String[] args)  {
        new DatabaseOrm("dependencies",
            new Storage(null, null)
        );

    }
}