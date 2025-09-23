package kg.isagulova.to_do_app.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "todos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private boolean completed = false;

    @Column(name = "due_date")
    private LocalDate dueDate; // <-- новое поле

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // привязка к пользователю
}