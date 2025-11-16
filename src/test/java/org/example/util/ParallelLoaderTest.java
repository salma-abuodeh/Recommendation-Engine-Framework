package org.example.util;

import org.example.model.*;
import org.junit.jupiter.api.*;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParallelLoaderTest {

    static Path resources;
    ParallelLoader loader;

    @BeforeAll
    static void initPaths() {
        resources = Path.of("src/main/resources");
    }

    @BeforeEach
    void setup() {
        loader = new ParallelLoader();
    }

    @Test
    void testLoadAll() throws Exception {

        ParallelLoader.LoadedData data =
                loader.loadAll(resources);

        assertNotNull(data);
        assertNotNull(data.books());
        assertNotNull(data.movies());
        assertNotNull(data.courses());
        assertNotNull(data.users());

        assertFalse(data.books().isEmpty());
        assertFalse(data.movies().isEmpty());
        assertFalse(data.courses().isEmpty());
        assertFalse(data.users().isEmpty());

        assertEquals(20, data.books().size());
        assertEquals(20, data.movies().size());
        assertEquals(20, data.courses().size());
        assertEquals(10, data.users().size());

        // تأكيد قراءة من CSV
        Book b = data.books().get(0);
        assertEquals("B001", b.getId());
        assertEquals("The Pragmatic Programmer", b.getTitle());

        //  تأكيد قراءة فيلم معيّن
        Movie m = data.movies().get(0);
        assertEquals("M001", m.getId());
        assertEquals("Inception", m.getTitle());
    }
    @Test
    void testShutdown() {
        loader.shutdown();

        assertTrue(loader
                .getClass()
                .getDeclaredFields()[0]
                .getType()
                .getSimpleName()
                .contains("ExecutorService"));

        // ما في طريقة على طول نفحص shutdown إلا انو ما يرمي اكسبشن
        assertDoesNotThrow(() -> loader.shutdown());
    }

}
