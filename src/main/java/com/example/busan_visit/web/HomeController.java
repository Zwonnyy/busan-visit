package com.example.busan_visit.web;

import com.example.busan_visit.domain.Comment;
import com.example.busan_visit.domain.Post;
import com.example.busan_visit.domain.PostLike;
import com.example.busan_visit.repository.*;
import com.example.busan_visit.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final PlaceRepository placeRepo;
    private final FestivalRepository festivalRepo;
    private final PostRepository postRepo;
    private final CourseRepository courseRepo;
    private final ReviewRepository reviewRepo;
    private final SiteUserRepository userRepo;
    private final PostLikeRepository likeRepo;
    private final CommentRepository commentRepo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("featuredSpots", placeRepo.findAll());
        model.addAttribute("festivals", festivalRepo.findAll());
        model.addAttribute("recentPosts", postRepo.findAllByOrderByCreatedAtDesc().stream().limit(5).toList());
        model.addAttribute("currentPage", "home");
        return "index";
    }

    @GetMapping("/places")
    public String places(Model model) {
        model.addAttribute("attractions", placeRepo.findAll());
        model.addAttribute("festivals", festivalRepo.findAll());
        model.addAttribute("currentPage", "places");
        return "places";
    }

    @GetMapping("/places/{id}")
    public String placeDetail(@PathVariable Integer id, Model model) {
        placeRepo.findById(id).ifPresent(p -> model.addAttribute("place", p));
        model.addAttribute("relatedPlaces",
            placeRepo.findAll().stream().filter(p -> !p.getId().equals(id)).limit(3).toList());
        model.addAttribute("reviews", reviewRepo.findByTargetTypeAndTargetIdOrderByCreatedAtDesc("PLACE", id));
        model.addAttribute("currentPage", "places");
        return "place-detail";
    }

    @GetMapping("/recommend")
    public String recommend(Model model) {
        List<com.example.busan_visit.domain.Course> all = new ArrayList<>(courseRepo.findAll());
        Collections.shuffle(all);
        model.addAttribute("courses", all.stream().limit(3).toList());
        model.addAttribute("currentPage", "recommend");
        return "recommend";
    }

    @GetMapping("/festivals/{id}")
    public String festivalDetail(@PathVariable Integer id, Model model) {
        festivalRepo.findById(id).ifPresent(f -> model.addAttribute("festival", f));
        model.addAttribute("relatedFestivals",
            festivalRepo.findAll().stream().filter(f -> !f.getId().equals(id)).limit(3).toList());
        model.addAttribute("reviews", reviewRepo.findByTargetTypeAndTargetIdOrderByCreatedAtDesc("FESTIVAL", id));
        model.addAttribute("currentPage", "places");
        return "festival-detail";
    }

    // ── 게시판 ──────────────────────────────────────────────────

    @GetMapping("/board")
    public String board(Model model) {
        List<Post> posts = postRepo.findAllByOrderByCreatedAtDesc();
        Map<Integer, Long> likeCounts = posts.stream()
            .collect(Collectors.toMap(Post::getId, p -> likeRepo.countByPostId(p.getId())));
        Map<Integer, Long> commentCounts = posts.stream()
            .collect(Collectors.toMap(Post::getId, p -> commentRepo.countByPostId(p.getId())));
        model.addAttribute("posts", posts);
        model.addAttribute("likeCounts", likeCounts);
        model.addAttribute("commentCounts", commentCounts);
        model.addAttribute("currentPage", "board");
        return "board";
    }

    @GetMapping("/board/write")
    public String writeForm(Model model) {
        model.addAttribute("currentPage", "board");
        return "post-write";
    }

    @PostMapping("/board/write")
    public String writePost(@RequestParam String title,
                            @RequestParam String content,
                            @AuthenticationPrincipal CustomUserDetails userDetails) {
        Post post = new Post();
        post.setTitle(title.trim());
        post.setContent(content.trim());
        post.setAuthor(userDetails.getNickname());
        post.setViews(0);
        post.setCreatedAt(LocalDateTime.now());
        Post saved = postRepo.save(post);
        return "redirect:/board/" + saved.getId();
    }

    @GetMapping("/board/{id}")
    public String postDetail(@PathVariable Integer id, Model model, Authentication authentication) {
        postRepo.findById(id).ifPresent(p -> {
            p.setViews(p.getViews() == null ? 1 : p.getViews() + 1);
            postRepo.save(p);
            model.addAttribute("post", p);
        });

        long likeCount = likeRepo.countByPostId(id);
        model.addAttribute("likeCount", likeCount);
        model.addAttribute("comments", commentRepo.findByPostIdOrderByCreatedAtAsc(id));

        boolean hasLiked = false;
        if (authentication != null && authentication.isAuthenticated()
                && authentication.getPrincipal() instanceof CustomUserDetails ud) {
            hasLiked = likeRepo.existsByPostIdAndUserId(id, ud.getUserId());
        }
        model.addAttribute("hasLiked", hasLiked);
        model.addAttribute("currentPage", "board");
        return "post-detail";
    }

    // ── 좋아요 토글 ─────────────────────────────────────────────

    @PostMapping("/board/{id}/like")
    public String toggleLike(@PathVariable Integer id,
                              @AuthenticationPrincipal CustomUserDetails userDetails) {
        likeRepo.findByPostIdAndUserId(id, userDetails.getUserId())
            .ifPresentOrElse(
                likeRepo::delete,
                () -> likeRepo.save(new PostLike(id, userDetails.getUserId()))
            );
        return "redirect:/board/" + id;
    }

    // ── 댓글 등록 ───────────────────────────────────────────────

    @PostMapping("/board/{id}/comment")
    public String addComment(@PathVariable Integer id,
                              @RequestParam String content,
                              @AuthenticationPrincipal CustomUserDetails userDetails) {
        postRepo.findById(id).ifPresent(post ->
            userRepo.findByUsername(userDetails.getUsername()).ifPresent(user ->
                commentRepo.save(new Comment(post, user, content.trim()))
            )
        );
        return "redirect:/board/" + id + "#comments";
    }
}
