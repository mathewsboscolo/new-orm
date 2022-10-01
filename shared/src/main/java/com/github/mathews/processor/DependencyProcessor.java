package com.github.mathews.processor;

import com.github.mathews.dependency.Dependency;
import com.github.mathews.helper.ClassLoaderHelper;
import lombok.Getter;
import lombok.SneakyThrows;

import java.io.File;
import java.net.URLClassLoader;
import java.util.Objects;

@Getter
public class DependencyProcessor {

    private final String rawFolder;
    private final String[] dependencies;

    public DependencyProcessor(String rawFolder, String... dependencies) {
        this.rawFolder = rawFolder;
        this.dependencies = dependencies;
    }

    public DependencyProcessor download() {
        for (String dependency : dependencies) parse(dependency.split(":"))
            .download(rawFolder);
        return this;
    }

    @SneakyThrows
    public DependencyProcessor applyClassloader() {
        final File folder = new File(rawFolder);
        if (!folder.isDirectory()) return this;

        final URLClassLoader systemClassLoader = (URLClassLoader) ClassLoader.getSystemClassLoader();
        for (File file : Objects.requireNonNull(folder.listFiles())) {
            if (!file.getName().endsWith(".jar")) continue;

            System.out.println("loaded on classloader -> " + file.getName());
            ClassLoaderHelper.addURL(systemClassLoader, file.toURI());
        }
        return this;
    }

    private Dependency parse(String[] split) {
        return new Dependency(split[0], split[3], split[1], split[2]);
    }
}
