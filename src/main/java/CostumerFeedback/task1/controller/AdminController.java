package CostumerFeedback.task1.controller;

import CostumerFeedback.task1.DTO.FeedbackRequest;
import CostumerFeedback.task1.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final FeedbackService feedbackService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("feedbacks", feedbackService.getAllFeedbacks());
        return "admin-dashboard";
    }

    @GetMapping("/delete/{id}")
    public String deleteFeedback(@PathVariable Long id) {

        feedbackService.deleteFeedback(id);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/update/{id}")
    public String updateFeedback(@PathVariable Long id, FeedbackRequest request) {

        feedbackService.updateFeedback(id, request);
        return "redirect:/admin/dashboard";
    }
}