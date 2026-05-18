package com.eventticket.service;
import com.eventticket.model.Review;
import com.eventticket.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class ReviewService {
    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public List<Review> getReviewsByEventId(String eventId) {
        return reviewRepository.findByEventId(eventId);
    }

    public Review createReview(Review review) {
        reviewRepository.save(review);
        return review;
    }

    public void deleteReview(String id) {
        reviewRepository.delete(id);
    }
}
