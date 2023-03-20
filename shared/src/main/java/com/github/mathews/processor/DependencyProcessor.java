package com.github.mathews.processor;

import com.github.mathews.dependency.Dependency;
import com.github.mathews.helper.ClassLoaderHelper;
import lombok.Getter;
import lombok.SneakyThrows;

import java.io.File;
import java.io.FilenameFilter;
import java.net.URLClassLoader;
import java.util.Objects;

@Getter
public class DependencyProcessor {

    private final File folder;
    private final String[] dependencies;

    public DependencyProcessor(String rawFolder, String... dependencies) {
        this.folder = new File(rawFolder);
        this.dependencies = dependencies;
    }

    public DependencyProcessor download() {
        if (!folder.isDirectory()) return this;

        for (String rawDependency : dependencies) {
            final Dependency dependency = parseDependency(rawDependency.split(":"));

            final File[] files = folder.listFiles(($, name) ->
                name.equals(dependency.getPomName()) || name.equals(dependency.getJarName())
            );
            if (files == null || files.length > 0) {
                System.out.printf("Skipping %s dependency download, already exists.%n", dependency.getName());
                continue;
            }
            dependency.download(folder);
        }
        return this;
    }

    @SneakyThrows
    public void applyClassloader() {
        if (!folder.isDirectory()) return;

        final URLClassLoader systemClassLoader = (URLClassLoader) ClassLoader.getSystemClassLoader();
        for (File file : Objects.requireNonNull(folder.listFiles())) {
            if (!file.getName().endsWith(".jar")) continue;

            ClassLoaderHelper.addURL(systemClassLoader, file.toURI());
        }
    }

    private Dependency parseDependency(String[] split) {
        return new Dependency(split[0], split[3], split[1], split[2]);
    }
}
