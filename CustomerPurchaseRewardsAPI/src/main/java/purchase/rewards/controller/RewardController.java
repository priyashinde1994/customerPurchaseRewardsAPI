package purchase.rewards.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import purchase.rewards.model.Transaction;
import purchase.rewards.service.RewardService;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    @GetMapping
    public ResponseEntity<Map<Long, Map<Month, Integer>>> getRewards() {
        List<Transaction> transactions = mockData();
        return ResponseEntity.ok(rewardService.calculateMonthlyRewards(transactions));
    }

    private List<Transaction> mockData() {
        return List.of(
                new Transaction(1L, 101L, LocalDate.of(2026, 1, 15), 120),
                new Transaction(2L, 101L, LocalDate.of(2026, 2, 10), 75),
                new Transaction(3L, 102L, LocalDate.of(2026, 1, 20), 200),
                new Transaction(4L, 102L, LocalDate.of(2026, 3, 5), 50)
        );
    }
}

