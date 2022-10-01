package com.github.mathews.helper;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;

public class ClassLoaderHelper
{

    private static final Method ADD_URL_METHOD;

    static
    {
        final Method addURL;

        // open the classloader module for java9+ so it wont have a warning
        try
        {
            openUrlClassLoaderModule();
        }
        catch (Throwable ignored)
        {
            // ignore exception. Java 8 wont have the module, so it wont matter if we ignore it
            // cause there will be no warning
        }

        try
        {
            addURL = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
            addURL.setAccessible(true);
        }
        catch (NoSuchMethodException exception)
        {
            throw new AssertionError(exception);
        }

        ADD_URL_METHOD = addURL;
    }

    private ClassLoaderHelper()
    {
        throw new AssertionError("This class cannot be instantiated.");
    }

    public static void addURL(final URLClassLoader classLoader, final URI url)
    {
        try
        {
            ADD_URL_METHOD.invoke(classLoader, url.toURL());
        }
        catch (IllegalAccessException | InvocationTargetException exception)
        {
            throw new IllegalArgumentException(exception);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @SuppressWarnings("JavaReflectionInvocation")
    private static void openUrlClassLoaderModule() throws Exception
    {
        // Taken from LuckPerms

        Class<?> moduleClass = Class.forName("java.lang.Module");
        Method getModuleMethod = Class.class.getMethod("getModule");
        Method addOpensMethod = moduleClass.getMethod("addOpens", String.class, moduleClass);

        Object urlClassLoaderModule = getModuleMethod.invoke(URLClassLoader.class);
        Object thisModule = getModuleMethod.invoke(ClassLoaderHelper.class);

        addOpensMethod.invoke(urlClassLoaderModule, URLClassLoader.class.getPackage().getName(), thisModule);
    }
}