package com.saurabh.imdb;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class MovieApplicationTest {

    @Test
    void contextLoads() {
        // This test ensures that the Spring Boot application context loads successfully
        // If there are any configuration issues, this test will fail
        assertTrue(true, "Application context should load successfully");
    }

    @Test
    void mainMethodExists() {
        // Test that the main method exists and can be called
        try {
            MovieApplication.class.getMethod("main", String[].class);
            assertTrue(true, "Main method should exist");
        } catch (NoSuchMethodException e) {
            fail("Main method should exist");
        }
    }

    @Test
    void mainMethodIsStatic() {
        // Test that the main method is static
        try {
            var mainMethod = MovieApplication.class.getMethod("main", String[].class);
            assertTrue(java.lang.reflect.Modifier.isStatic(mainMethod.getModifiers()), 
                      "Main method should be static");
        } catch (NoSuchMethodException e) {
            fail("Main method should exist");
        }
    }

    @Test
    void mainMethodIsPublic() {
        // Test that the main method is public
        try {
            var mainMethod = MovieApplication.class.getMethod("main", String[].class);
            assertTrue(java.lang.reflect.Modifier.isPublic(mainMethod.getModifiers()), 
                      "Main method should be public");
        } catch (NoSuchMethodException e) {
            fail("Main method should exist");
        }
    }

    @Test
    void mainMethodReturnsVoid() {
        // Test that the main method returns void
        try {
            var mainMethod = MovieApplication.class.getMethod("main", String[].class);
            assertEquals(void.class, mainMethod.getReturnType(), 
                        "Main method should return void");
        } catch (NoSuchMethodException e) {
            fail("Main method should exist");
        }
    }

    @Test
    void mainMethodTakesStringArray() {
        // Test that the main method takes String[] as parameter
        try {
            var mainMethod = MovieApplication.class.getMethod("main", String[].class);
            Class<?>[] parameterTypes = mainMethod.getParameterTypes();
            assertEquals(1, parameterTypes.length, 
                        "Main method should have exactly one parameter");
            assertEquals(String[].class, parameterTypes[0], 
                        "Main method parameter should be String[]");
        } catch (NoSuchMethodException e) {
            fail("Main method should exist");
        }
    }

    @Test
    void applicationClassIsAnnotatedWithSpringBootApplication() {
        // Test that the class has the @SpringBootApplication annotation
        assertTrue(MovieApplication.class.isAnnotationPresent(
            org.springframework.boot.autoconfigure.SpringBootApplication.class),
            "MovieApplication should be annotated with @SpringBootApplication");
    }

    @Test
    void applicationClassIsPublic() {
        // Test that the class is public
        assertTrue(java.lang.reflect.Modifier.isPublic(MovieApplication.class.getModifiers()),
                  "MovieApplication class should be public");
    }

    @Test
    void applicationClassIsNotAbstract() {
        // Test that the class is not abstract
        assertFalse(java.lang.reflect.Modifier.isAbstract(MovieApplication.class.getModifiers()),
                   "MovieApplication class should not be abstract");
    }

    @Test
    void applicationClassIsNotFinal() {
        // Test that the class is not final
        assertFalse(java.lang.reflect.Modifier.isFinal(MovieApplication.class.getModifiers()),
                   "MovieApplication class should not be final");
    }

    @Test
    void applicationClassHasDefaultConstructor() {
        // Test that the class has a default constructor
        try {
            MovieApplication.class.getDeclaredConstructor();
            assertTrue(true, "MovieApplication should have a default constructor");
        } catch (NoSuchMethodException e) {
            fail("MovieApplication should have a default constructor");
        }
    }

    @Test
    void applicationClassConstructorIsPublic() {
        // Test that the default constructor is public
        try {
            var constructor = MovieApplication.class.getDeclaredConstructor();
            assertTrue(java.lang.reflect.Modifier.isPublic(constructor.getModifiers()),
                      "Default constructor should be public");
        } catch (NoSuchMethodException e) {
            fail("MovieApplication should have a default constructor");
        }
    }

    @Test
    void applicationCanBeInstantiated() {
        // Test that the application can be instantiated
        assertDoesNotThrow(() -> {
            new MovieApplication();
        }, "MovieApplication should be instantiable");
    }

    @Test
    void applicationClassNameIsCorrect() {
        // Test that the class name is correct
        assertEquals("MovieApplication", MovieApplication.class.getSimpleName(),
                    "Class name should be MovieApplication");
    }

    @Test
    void applicationPackageIsCorrect() {
        // Test that the package is correct
        assertEquals("com.saurabh.imdb", MovieApplication.class.getPackage().getName(),
                    "Package should be com.saurabh.imdb");
    }
}
