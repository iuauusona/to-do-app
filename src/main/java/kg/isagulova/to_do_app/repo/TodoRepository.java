package kg.isagulova.to_do_app.repo;

import kg.isagulova.to_do_app.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
