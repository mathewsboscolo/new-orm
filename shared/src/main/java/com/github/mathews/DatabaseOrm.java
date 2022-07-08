package com.github.mathews;

import lombok.Getter;
import org.eclipse.aether.artifact.Artifact;
import org.eclipse.aether.artifact.DefaultArtifact;
import org.eclipse.aether.resolution.ArtifactRequest;
import org.jetbrains.annotations.NotNull;

/**
 * @author github.com/Mboscolo1
 */
@Getter
public class DatabaseOrm {

    private final Storage storage;

    public DatabaseOrm(@NotNull Storage storage) {
        /*new DependencyProcessor(
            "com.github.jsqlparser:jsqlparser:4.4",
            "org.reflections:reflections:0.9.11",
            "org.apache.commons:commons-lang3:3.0"
        );*/


        /*new AnnotationProcessor();*/

        this.storage = storage;
    }

    public static void main(String[] args) {
        final Artifact artifact = new DefaultArtifact("com.github.jsqlparser:jsqlparser:4.4");

        final ArtifactRequest request = new ArtifactRequest();
        request.setArtifact(artifact);

        System.out.println(request);
    }
}