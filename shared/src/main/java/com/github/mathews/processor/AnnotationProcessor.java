package com.github.mathews.processor;

import com.github.mathews.annotation.Entity;
import com.github.mathews.subscription.EntitySubscriptionService;
import lombok.Getter;
import org.reflections.Reflections;
import org.reflections.scanners.SubTypesScanner;
import org.reflections.scanners.TypeAnnotationsScanner;
import org.reflections.util.ClasspathHelper;

import java.lang.annotation.Annotation;
import java.util.function.BiFunction;

/**
 * @author github.com/Mboscolo1
 */
@Getter
public class AnnotationProcessor {

    private final Reflections reflections;
    private final EntitySubscriptionService service;

    public AnnotationProcessor() {
        this.reflections = new Reflections(ClasspathHelper.forJavaClassPath(),
            new SubTypesScanner(), new TypeAnnotationsScanner()
        );
        this.service = new EntitySubscriptionService();

        process(Entity.class, (annotation, clazz) -> service.subscribe((Entity) annotation, clazz));
    }

    private <T extends Annotation> void process(
        Class<? extends Annotation> annotation, BiFunction<T, Class<?>, Boolean> function
    ) {
        for (Class<?> clazz : this.reflections.getTypesAnnotatedWith(annotation))
            function.apply((T) clazz.getAnnotation(annotation), clazz);
    }
}