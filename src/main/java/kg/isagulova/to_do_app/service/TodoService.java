package kg.isagulova.to_do_app.service;

import kg.isagulova.to_do_app.entity.Todo;
import kg.isagulova.to_do_app.entity.User;
import kg.isagulova.to_do_app.repo.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/*
TodoService — сервисный класс для управления задачами (Todo) текущего пользователя.

Основные функции и методы:

1. getTodos(Boolean status, String dueDateStr, String query)
   - Получает список всех задач текущего пользователя.
   - Поддерживает фильтрацию:
       • по статусу выполнения (completed)
       • по дате выполнения (dueDate)
       • по тексту в заголовке или описании (query, поиск без учёта регистра)
   - Возвращает отфильтрованный список задач.

2. createTodo(Todo todo)
   - Создаёт новую задачу.
   - Автоматически привязывает задачу к текущему пользователю.
   - Сохраняет задачу в базе данных через TodoRepository.
   - Возвращает сохранённый объект Todo.

3. updateTodo(Long id, Todo updatedTodo)
   - Обновляет существующую задачу по её ID.
   - Проверяет, что задача принадлежит текущему пользователю.
   - Обновляет заголовок, описание, статус выполнения и дату выполнения.
   - Сохраняет изменения и возвращает обновлённый объект.

4. deleteTodo(Long id)
   - Удаляет задачу по ID.
   - Проверяет, что задача принадлежит текущему пользователю.
   - Удаляет задачу из базы данных.

Ключевое:
- Используется AuthUtil для получения текущего пользователя и обеспечения безопасности.
- Методы выбрасывают RuntimeException при отсутствии доступа или если задача не найдена.
- Поддерживается фильтрация и поиск по ключевым полям задач.
*/

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;
    private final AuthUtil authUtil;

    public List<Todo> getTodos(Boolean status, String dueDateStr, String query) {
        User current = authUtil.getCurrentUser(); // выбрасывает, если не авторизован
        List<Todo> todos = todoRepository.findByUser(current);

        return todos.stream()
                // фильтр по статусу (completed)
                .filter(t -> status == null || t.isCompleted() == status)
                // фильтр по dueDate (точное совпадение)
                .filter(t -> {
                    if (dueDateStr == null || dueDateStr.isBlank()) return true;
                    try {
                        LocalDate d = LocalDate.parse(dueDateStr); // формат yyyy-MM-dd
                        return d.equals(t.getDueDate());
                    } catch (Exception e) {
                        // Некорректный формат даты — игнорируем фильтр или можно бросить исключение
                        return false;
                    }
                })
                // поиск по title или description (contains ignore-case)
                .filter(t -> {
                    if (query == null || query.isBlank()) return true;
                    String q = query.toLowerCase(Locale.ROOT);
                    boolean inTitle = t.getTitle() != null && t.getTitle().toLowerCase(Locale.ROOT).contains(q);
                    boolean inDesc  = t.getDescription() != null && t.getDescription().toLowerCase(Locale.ROOT).contains(q);
                    return inTitle || inDesc;
                })
                .collect(Collectors.toList());
    }

    public Todo createTodo(Todo todo) {
        todo.setUser(authUtil.getCurrentUser());
        return todoRepository.save(todo);
    }

    public Todo updateTodo(Long id, Todo updatedTodo) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Задача не найдена"));

        if (!todo.getUser().equals(authUtil.getCurrentUser())) {
            throw new RuntimeException("Нет доступа к этой задаче");
        }

        todo.setTitle(updatedTodo.getTitle());
        todo.setDescription(updatedTodo.getDescription());
        todo.setCompleted(updatedTodo.isCompleted());
        todo.setDueDate(updatedTodo.getDueDate());
        return todoRepository.save(todo);
    }

    public void deleteTodo(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Задача не найдена"));

        if (!todo.getUser().equals(authUtil.getCurrentUser())) {
            throw new RuntimeException("Нет доступа к этой задаче");
        }
        todoRepository.delete(todo);
    }
}
