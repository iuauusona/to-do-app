
package kg.isagulova.to_do_app.repo;

import kg.isagulova.to_do_app.entity.Todo;
import kg.isagulova.to_do_app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByUser(User user);
}
