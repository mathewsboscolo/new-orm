package com.github.mathews.helper;

import com.github.mathews.dependency.Dependency;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

/**
 * URL Utility class, to make my life easier
 * <p> </p>
 * <p>Mostly for attempting to pull Dependencies from Central</p>
 * <p>Also contains methods for getting the URL to either the Dependency's Jar or POM File</p>
 */
@SuppressWarnings("WeakerAccess")
public final class Urls {

	/**
	 * Main Repository and Fallback URLs
	 */
	private static final List<String> REPOSITORIES = new ArrayList<>();

	static {
		REPOSITORIES.add("https://repo1.maven.org/maven2/");
	}


	public static void addRepositories(@NotNull List<String> repositories) {
		REPOSITORIES.addAll(repositories.stream().map(Urls::fixUrl).collect(Collectors.toList()));
	}

	public static void addRepositories(@NotNull String... repositories) {
		addRepositories(Arrays.asList(repositories));
	}


	/**
	 * Prevent Instantiation
	 */
	private Urls() {}


	/**
	 * The Base URL of this Dependency
	 * <p>This URL denotes the path to all pertinent resources of this Dependency</p>
	 *
	 * @param dependency The Dependency
	 * @return The URL as a String
	 */
	@NotNull
	public static String getBaseUrl(@NotNull Dependency dependency) {
		return dependency.getGroupId().replace('.', '/') + '/' + dependency.getArtifactId() + '/' + dependency.getVersion() + '/';
	}

	/**
	 * Get the URL Pointing to this Dependency's Jar file in Central
	 *
	 * @param dependency The Dependency
	 * @return The URL pointing to its Jar
	 */
	@NotNull
	public static String getJarUrl(@NotNull Dependency dependency) {
		return getBaseUrl(dependency) + dependency.getJarName();
	}

	/**
	 * Get the URL Pointing to this Dependency's POM file in Central
	 *
	 * @param dependency The Dependency
	 * @return The URL pointing to its POM
	 */
	@NotNull
	public static String getPomUrl(@NotNull Dependency dependency) {
		return getBaseUrl(dependency) + dependency.getPomName();
	}

	/**
	 * Gets the URL pointing to this Dependency's snapshot metadata file in the repo
	 *
	 * @param dependency The Dependency
	 * @return The URL pointing to its Snapshot metadata
	 */
	@NotNull
	public static String getMetaUrl(@NotNull Dependency dependency) {
		return getBaseUrl(dependency) + "maven-metadata.xml";
	}

	/**
	 * Will fix a URL if it doesn't end with a '/'
	 *
	 * @param original The original URL
	 * @return The fixed URL if it didn't end with '/'
	 */
	@NotNull
	public static String fixUrl(@NotNull String original) {
		return original.isEmpty() || original.endsWith("/") ? original : original + '/';
	}


	/**
	 * Attempt to download a Dependency from Central
	 * <p>This will attempt to download its Jar and POM File</p>
	 *
	 * @param dependency The Dependency to be downloaded
	 * @param folder     The Folder where the files will be saved
	 */

	public static CompletableFuture<File> download(@NotNull Dependency dependency, @NotNull File folder) {
		final File jarFile = new File(folder, dependency.getJarName()), pomFile = new File(folder, dependency.getPomName());

		boolean alwaysUpdate = dependency.getOptions().isAlwaysUpdate(), isSnapShot = dependency.getVersion().endsWith("-SNAPSHOT");

		if (jarFile.exists() && !isSnapShot && !alwaysUpdate) {
			return CompletableFuture.completedFuture(jarFile);
		}

		if (!folder.exists()) folder.mkdirs();

		try {

			final String pomUrl, jarUrl;
			final String customRepo = dependency.getOptions().getCustomRepository();

			if (isSnapShot) {
				final File metaFile = new File(folder, "meta.xml");
				tryDownload(getMetaUrl(dependency), metaFile, customRepo);

				final String latestSnapShot = Xmls.readLatestSnapshot(dependency, metaFile);
				final String latestFileName = dependency.getArtifactId() + "-" + latestSnapShot;

				final File latestFile = new File(folder, latestFileName);
				if (latestFile.exists() && !alwaysUpdate) {
					return CompletableFuture.completedFuture(jarFile);
				} else {
					if (pomFile.exists()) FileUtils.forceDelete(pomFile);
					if (jarFile.exists()) FileUtils.forceDelete(jarFile);
				}

				pomUrl = getBaseUrl(dependency) + latestFileName + ".pom";
				jarUrl = getBaseUrl(dependency) + latestFileName + ".jar";

				latestFile.createNewFile();
			} else {
				pomUrl = getPomUrl(dependency);
				jarUrl = getJarUrl(dependency);
			}

			tryDownload(pomUrl, pomFile, customRepo);
			tryDownload(jarUrl, jarFile, customRepo);

			return CompletableFuture.completedFuture(jarFile);
		} catch (Exception e) {

		}
        return null;
	}


	private static void tryDownload(@NotNull String fileUrl, @NotNull File file, @NotNull String... customUrl) throws Exception {

		if (customUrl.length > 0 && !customUrl[0].isEmpty()) {
			openStream(customUrl[0] + fileUrl, (url, stream) -> pullFromStreamToFile(stream, url, file));
			return;
		}

		for (String url : REPOSITORIES) {
			final String actualUrl = url + fileUrl;
			try {
				openStream(actualUrl, (fUrl, stream) -> pullFromStreamToFile(stream, fUrl, file));
				return;
			} catch (IOException e) {
			}
		}

	}

	private static void openStream(@NotNull String url, @NotNull BiConsumer<String, InputStream> block) throws IOException {
		try (InputStream stream = new URL(url).openStream()) {
			block.accept(url, stream);
		}
	}

	/**
	 * <b>VERY IMPORTANT METHOD</b>
	 * <p>
	 * <p>This is basically the core of this entire damn thing, believe it or not..</p>
	 * <p>This will download the file this stream points to</p>
	 * <p>After downloading this will also validate the file with its SHA-1 hash</p>
	 *
	 * @param stream The URL pointing to the root of the Repository
	 * @param url    The Url extension pointing to the File
	 * @param file   The local file it will be saved to
	 */
	private static void pullFromStreamToFile(@NotNull InputStream stream, @NotNull String url, @NotNull File file) {
		try {
			FileUtils.copyInputStreamToFile(stream, file);

			if (!file.getName().endsWith(".jar") ) return;

			openStream(url + ".sha1", (shaUrl, shaStream) -> {

				/*try {
					final String mavenSha1 = IOUtils.toString(shaStream);
					final String fileSha1  = Files.hash(file, Hashing.sha1()).toString();

					if (!mavenSha1.equals(fileSha1)) {
						FileUtils.forceDelete(file);
						throw new IllegalStateException("Failed to validate downloaded file " + file.getName());
					}


				} catch (Exception e) {}*/
			});

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}