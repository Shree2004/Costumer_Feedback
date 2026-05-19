package CostumerFeedback.task1.controller;

import CostumerFeedback.task1.DTO.FeedbackRequest;
import CostumerFeedback.task1.entity.User;
import CostumerFeedback.task1.service.AuthService;
import CostumerFeedback.task1.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService;
    private final AuthService authService;

    @GetMapping
    public String feedbackPage( Model model, Authentication authentication) {

        User user = authService.findByUsername(authentication.getName());
        model.addAttribute("feedbacks", feedbackService.getFeedbacksByUser(user));

        return "feedback";
    }

    @PostMapping("/add")
    public String addFeedback(FeedbackRequest request, Authentication authentication) {

        User user = authService.findByUsername(authentication.getName());
        feedbackService.addFeedback(request, user);

        return "redirect:/feedback";
    }

    @GetMapping("/delete/{id}")
    public String deleteFeedback(@PathVariable Long id) {

        feedbackService.deleteFeedback(id);
        return "redirect:/feedback";
    }

    @PostMapping("/update/{id}")
    public String updateFeedback(@PathVariable Long id, FeedbackRequest request) {
        feedbackService.updateFeedback(id, request);
        return "redirect:/feedback";
    }
}

