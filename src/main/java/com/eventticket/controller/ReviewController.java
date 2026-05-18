package com.eventticket.controller;
import com.eventticket.model.Review;
import com.eventticket.service.ReviewService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")

public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping

    public List<Review> getAllReviews() {
        return reviewService.getAllReviews();
    }

    @GetMapping("/event/{eventId}")

    public List<Review> getEventReviews(@PathVariable String eventId) {
        return reviewService.getReviewsByEventId(eventId);
    }

    @PostMapping

    public Review createReview(@RequestBody Review review) {
        return reviewService.createReview(review);
    }

    @PutMapping("/{id}")

    public Review updateReview(@PathVariable String id, @RequestBody Review review) {
        review.setReviewID(id);
        return reviewService.createReview(review);
    }

    @DeleteMapping("/{id}")

    public void deleteReview(@PathVariable String id) {
        reviewService.deleteReview(id);
    }
}
