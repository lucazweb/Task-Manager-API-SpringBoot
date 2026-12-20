package dio.taskmanager.domain;

import dio.taskmanager.infrastructure.repository.InMemoryTaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

public abstract class TaskRepositoryTest {

    TaskRepository repository;

    protected abstract TaskRepository createRepository();

    @BeforeEach
    public void setUp() {
        this.repository = createRepository();
    }

    @Test
    void should_save_and_retrive_task_by_id() {
        var task = new Task("Estudar Design Patterns", String.valueOf(Optional.empty()));
        var saved = repository.save(task);
        Optional<Task> result = repository.findById(saved.getId());
        assertNotNull(result);
    }

    @Test
    void should_return_task_list() {
        var task1 = new Task("Estudar Design Patterns", String.valueOf(Optional.empty()));
        var task2 = new Task("Preparar mais café", String.valueOf(Optional.empty()));
        var task3 = new Task("Estudar Nodejs", String.valueOf(Optional.empty()));

        repository.save(task1);
        repository.save(task2);
        repository.save(task3);

        List<Task> expected = List.of(task1, task2, task3);

        List<Task> result = repository.findAll();
        assertNotNull(result);
        assertThat(result).hasSize(3);
        assertThat(result.get(1)).isEqualTo(task2);
    }

    @Test
    void should_delete_task_successfully() {
        var task1 = new Task("Estudar Design Patterns", String.valueOf(Optional.empty()));
        repository.save(task1);
        repository.delete(task1.getId());
        Optional<Task> result = repository.findById(task1.getId());
        List<Task> list = repository.findAll();
        assertThat(result).isEmpty();
    }

}