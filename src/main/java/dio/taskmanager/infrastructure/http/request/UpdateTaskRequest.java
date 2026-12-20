package dio.taskmanager.infrastructure.http.request;

import dio.taskmanager.application.input.UpdateTaskInput;
import dio.taskmanager.domain.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Optional;

public record UpdateTaskRequest(
        Optional<@Size(min = 3, max = 50 ) String> title,
        Optional<@Size(min = 3, max = 300) String> description,
        Optional<TaskStatus> status) {

    public UpdateTaskInput toInput() {
        return new UpdateTaskInput(title, description, status);
    }
}
