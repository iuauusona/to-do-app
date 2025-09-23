package kg.isagulova.to_do_app.controller;

import kg.isagulova.to_do_app.entity.Todo;
import kg.isagulova.to_do_app.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

/*
 TodoController — REST-контроллер для CRUD-операций над задачами (to-do).
 Эндпоинты позволяют:
 - Получить список задач (с фильтрацией по статусу, дате, текстовому запросу),
 - Создать новую задачу,
 - Обновить существующую задачу по её ID,
 - Удалить задачу по её ID.
 Все операции требуют авторизации через JWT.
 */

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
@Tag(name = "Tasks", description = "CRUD-операции для управления задачами")
public class TodoController {

    private final TodoService todoService;

    @GetMapping
    @Operation(
            summary = "Получить список задач",
            description = "Возвращает все задачи текущего пользователя с возможностью фильтрации по статусу, дате выполнения и поисковому запросу."
    )
    public List<Todo> getTodos(
            @RequestParam(required = false, name = "status") Boolean status,
            @RequestParam(required = false, name = "dueDate") String dueDate,
            @RequestParam(required = false, name = "query") String query
    ) {
        return todoService.getTodos(status, dueDate, query);
    }

    @PostMapping
    @Operation(
            summary = "Создать задачу",
            description = "Добавляет новую задачу в список текущего пользователя и возвращает созданный объект."
    )
    public Todo createTodo(@RequestBody Todo todo) {
        return todoService.createTodo(todo);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Обновить задачу",
            description = "Обновляет существующую задачу по её ID. Можно изменить заголовок, описание, статус и срок выполнения."
    )
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo todo) {
        return todoService.updateTodo(id, todo);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Удалить задачу",
            description = "Удаляет задачу по её ID. После удаления задача становится недоступной."
    )
    public void deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
    }
}
