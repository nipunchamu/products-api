
package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uk.ac.westminster.products_api.repository.InMemoryProductRepository;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {

        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        Product saved = repository.save(notes);

        assertNotNull(saved.getId());

        assertSame(
                notes,
                repository.findById(saved.getId()).get()
        );
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {

        var result = repository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteProduct() {

        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        Product saved = repository.save(notes);

        repository.delete(saved.getId());

        assertTrue(
                repository.findById(saved.getId()).isEmpty()
        );
    }
}
