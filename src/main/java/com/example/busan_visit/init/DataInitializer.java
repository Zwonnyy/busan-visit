package com.example.busan_visit.init;

import com.example.busan_visit.domain.Review;
import com.example.busan_visit.domain.SiteUser;
import com.example.busan_visit.repository.ReviewRepository;
import com.example.busan_visit.repository.SiteUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final SiteUserRepository userRepo;
    private final ReviewRepository reviewRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepo.count() > 0) return;

        SiteUser user1 = userRepo.save(new SiteUser("busan_lover", passwordEncoder.encode("1234"), "부산러버"));
        SiteUser user2 = userRepo.save(new SiteUser("haeundae_fan", passwordEncoder.encode("1234"), "해운대팬"));

        reviewRepo.saveAll(List.of(
            new Review(user1, "PLACE", 1, "해운대는 언제 봐도 최고예요! 특히 저녁 노을이 정말 예뻐요. 주변 맛집도 많아서 하루 종일 있어도 좋아요.", 5),
            new Review(user1, "PLACE", 3, "감천문화마을 골목골목이 너무 예쁘고 사진 찍기 딱 좋아요. 오래 걷다 보면 다리가 아프지만 그만한 가치가 있어요!", 5),
            new Review(user1, "FESTIVAL", 1, "광안리 불꽃축제는 정말 장관이에요! 자리 경쟁이 치열하지만 볼 가치는 충분해요. 미리 자리 잡는 걸 추천합니다.", 5),
            new Review(user1, "FESTIVAL", 4, "부산국제영화제를 현장에서 보다니 꿈만 같았어요. 유명 감독 무대인사도 봤고 평생 잊지 못할 경험이에요!", 5),
            new Review(user2, "PLACE", 1, "여름에 가면 사람이 정말 많지만 그 분위기 자체가 너무 좋아요. 필수 방문 코스! 새벽에 가면 조용하게 즐길 수 있어요.", 4),
            new Review(user2, "PLACE", 2, "광안대교를 바라보며 마시는 커피 한 잔, 야경도 정말 예쁘고 최고의 뷰예요. 저녁에 가는 걸 강력 추천해요!", 5),
            new Review(user2, "FESTIVAL", 2, "해운대 모래 조각이 정말 정교하고 신기했어요. 아이들도 너무 좋아했고 가족 나들이로 완벽했어요.", 4),
            new Review(user2, "PLACE", 5, "아이들과 함께 방문했는데 정말 교육적이고 재미있었어요! 무료 입장이라 더 좋고 전시가 정말 알차요.", 4)
        ));
    }
}
