package CostumerFeedback.task1.repositories;

import CostumerFeedback.task1.entity.Feedback;
import CostumerFeedback.task1.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByUser(User user);

}

