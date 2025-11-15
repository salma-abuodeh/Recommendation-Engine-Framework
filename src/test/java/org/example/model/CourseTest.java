package org.example.model;

import org.example.util.FileLoader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    static Path resources;

    @BeforeAll
    static void setup() {
        resources = Path.of("src/main/resources");
    }

    @Test
    void testLoadCourses_FromCSV() throws Exception {

        Path path = resources.resolve("courses.csv");

        List<Course> courses = FileLoader.loadCourses(path);


        assertNotNull(courses);
        assertFalse(courses.isEmpty());
        assertEquals(20, courses.size());


        Course c = courses.get(4);

        assertEquals("C005", c.getId());
        assertEquals("Cloud Computing Foundations", c.getTitle());
        assertEquals(4.4, c.getRating());
        assertEquals("Ian Goodfellow", c.getInstructor());
        assertEquals("Intermediate", c.getDifficulty());
        assertEquals("Cloud", c.getCategory());
    }

    @Test
    void testCourseToString_FromCSV() throws Exception {

        Path path = resources.resolve("courses.csv");
        List<Course> courses = FileLoader.loadCourses(path);

        Course c = courses.get(0);

        String out = c.toString();

        assertTrue(out.contains("C001"));
        assertTrue(out.contains("Introduction to Machine Learning"));
        assertTrue(out.contains("Andrew Ng"));
        assertTrue(out.contains("Intermediate"));
        assertTrue(out.contains("AI"));
        assertTrue(out.contains("4.8"));
    }
    @Test
    void testCourseRelevance_FromCSV() throws Exception {

        Path path = resources.resolve("courses.csv");
        List<Course> courses = FileLoader.loadCourses(path);

        Course c = courses.get(0);

        User user = new User(
                "U150",
                "Mohammad",
                List.of("AI", "Programming"),
                3.0
        );

        double score = c.relevance(user);

        assertEquals(5.8, score);
    }

    @Test
    void testRelevance_NoUser_FromCSV() throws Exception {
        Path path = resources.resolve("courses.csv");
        List<Course> courses = FileLoader.loadCourses(path);

        Course c = courses.get(5); // أي كورس

        double score = c.relevance(null);

        assertEquals(c.getRating(), score);
    }


}
