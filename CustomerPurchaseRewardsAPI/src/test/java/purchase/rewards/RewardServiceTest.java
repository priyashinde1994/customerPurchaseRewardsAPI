package purchase.rewards;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import purchase.rewards.service.RewardService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class RewardServiceTest {

    @Autowired
    private RewardService rewardService;

    @Test
    void testCalculatePoints() {
        assertEquals(90, rewardService.calculatePoints(120));
        assertEquals(25, rewardService.calculatePoints(75));
        assertEquals(0, rewardService.calculatePoints(40));
    }

    @Test
    void testNegativeAmountThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> rewardService.calculatePoints(-10));
    }
}
