package com.re.ex.service;

import com.re.ex.dto.ReviewRequest;
import com.re.ex.dto.ReviewResponse;
import com.re.ex.entity.Product;
import com.re.ex.entity.Review;
import com.re.ex.entity.User;
import com.re.ex.repository.OrderItemRepository;
import com.re.ex.repository.ProductRepository;
import com.re.ex.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    @Transactional
    public ReviewResponse createReview(User user, ReviewRequest request) {
        if (!orderItemRepository.existsByOrderUserIdAndProductId(user.getId(), request.getProductId())) {
            throw new RuntimeException("You can only review products you have purchased");
        }

        if (reviewRepository.existsByUserIdAndProductId(user.getId(), request.getProductId())) {
            throw new RuntimeException("You have already reviewed this product");
        }

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Review review = Review.builder()
                .user(user)
                .product(product)
                .rating(request.getRating())
                .comment(request.getComment())
                .createdDate(LocalDateTime.now())
                .build();

        reviewRepository.save(review);

        return toReviewResponse(review);
    }

    public List<ReviewResponse> getReviewsByProduct(Long productId) {
        return reviewRepository.findByProductIdOrderByCreatedDateDesc(productId)
                .stream()
                .map(this::toReviewResponse)
                .collect(Collectors.toList());
    }

    private ReviewResponse toReviewResponse(Review review) {
        return ReviewResponse.builder()
                .id(review.getId())
                .productId(review.getProduct().getId())
                .productName(review.getProduct().getName())
                .customerEmail(review.getUser().getEmail())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdDate(review.getCreatedDate())
                .build();
    }
}
