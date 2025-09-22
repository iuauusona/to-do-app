
package kg.isagulova.to_do_app.service;

import kg.isagulova.to_do_app.entity.Todo;
import kg.isagulova.to_do_app.repo.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;
    private final AuthUtil authUtil;

    public List<Todo> getTodos() {
        return todoRepository.findByUser(authUtil.getCurrentUser());
    }

    public Todo createTodo(Todo todo) {
        todo.setUser(authUtil.getCurrentUser());
        return todoRepository.save(todo);
    }

    public Todo updateTodo(Long id, Todo updatedTodo) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo не найден"));

        if (!todo.getUser().equals(authUtil.getCurrentUser())) {
            throw new RuntimeException("Нет доступа к этой задаче");
        }

        todo.setTitle(updatedTodo.getTitle());
        todo.setDescription(updatedTodo.getDescription());
        todo.setCompleted(updatedTodo.isCompleted());
        return todoRepository.save(todo);
    }

    public void deleteTodo(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo не найден"));

        if (!todo.getUser().equals(authUtil.getCurrentUser())) {
            throw new RuntimeException("Нет доступа к этой задаче");
        }

        todoRepository.delete(todo);
    }
}
