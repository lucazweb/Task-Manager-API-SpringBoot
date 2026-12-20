package dio.taskmanager.application;

import dio.taskmanager.domain.TaskId;
import dio.taskmanager.domain.TaskNotFoundException;
import dio.taskmanager.domain.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteTaskUsecase {
    private final TaskRepository repository;

    public DeleteTaskUsecase(TaskRepository repository) {
        this.repository = repository;
    }

    void execute(TaskId id) {

        if (this.repository.findById(id).isEmpty()) {
            throw new TaskNotFoundException(id);
        }

        this.repository.delete(id);
    }
}
