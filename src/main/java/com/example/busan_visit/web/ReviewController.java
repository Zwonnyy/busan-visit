package com.example.busan_visit.web;

import com.example.busan_visit.domain.Review;
import com.example.busan_visit.repository.ReviewRepository;
import com.example.busan_visit.repository.SiteUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewRepository reviewRepo;
    private final SiteUserRepository userRepo;

    @PostMapping("/reviews/place/{id}")
    public String addPlaceReview(@PathVariable Integer id,
                                  @RequestParam String content,
                                  @RequestParam Integer rating,
                                  @AuthenticationPrincipal UserDetails userDetails) {
        userRepo.findByUsername(userDetails.getUsername()).ifPresent(user ->
            reviewRepo.save(new Review(user, "PLACE", id, content, rating))
        );
        return "redirect:/places/" + id;
    }

    @PostMapping("/reviews/festival/{id}")
    public String addFestivalReview(@PathVariable Integer id,
                                     @RequestParam String content,
                                     @RequestParam Integer rating,
                                     @AuthenticationPrincipal UserDetails userDetails) {
        userRepo.findByUsername(userDetails.getUsername()).ifPresent(user ->
            reviewRepo.save(new Review(user, "FESTIVAL", id, content, rating))
        );
        return "redirect:/festivals/" + id;
    }
}