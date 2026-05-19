package CostumerFeedback.task1.service;

import CostumerFeedback.task1.DTO.FeedbackRequest;
import CostumerFeedback.task1.entity.Feedback;
import CostumerFeedback.task1.entity.User;
import CostumerFeedback.task1.repositories.FeedbackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public String addFeedback(FeedbackRequest request, User user) {

        Feedback feedback = new Feedback();
        feedback.setMessage(request.getMessage());
        feedback.setCreatedDate(LocalDate.now());
        feedback.setUser(user);

        feedbackRepository.save(feedback);

        return "Feedback added successfully";
    }

    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAll();
    }

    public Feedback getFeedbackById(Long id) {
        return feedbackRepository.findById(id).orElseThrow(() -> new RuntimeException("Feedback not found"));
    }

    public String updateFeedback(Long id, FeedbackRequest request) {

        Feedback feedback = getFeedbackById(id);
        feedback.setMessage(request.getMessage());

        feedbackRepository.save(feedback);

        return "Feedback updated successfully";
    }

    public String deleteFeedback(Long id) {

        Feedback feedback = getFeedbackById(id);
        feedbackRepository.delete(feedback);

        return "Feedback deleted successfully";
    }

    public List<Feedback> getFeedbacksByUser(User user) {
        return feedbackRepository.findByUser(user);
    }
}
