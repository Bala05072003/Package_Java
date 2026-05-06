package org.example;

import java.lang.annotation.*;

/**
 * Annotation for storing simple project metadata on a class.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface ProjectInfo {
    /**
     * The project author name.
     *
     * @return the author string
     */
    String author();

    /**
     * The project version string.
     *
     * @return the version string
     */
    String version();
}