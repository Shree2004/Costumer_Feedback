package CostumerFeedback.task1.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Feedback {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String message;
        private LocalDate createdDate;

        @ManyToOne
        @JoinColumn(name = "user_id")
        private User user;
}

