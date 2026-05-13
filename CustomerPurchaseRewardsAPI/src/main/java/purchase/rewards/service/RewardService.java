package purchase.rewards.service;

import org.springframework.stereotype.Service;
import purchase.rewards.model.Transaction;

import java.time.Month;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RewardService {

    public int calculatePoints(double amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        int points = 0;
        if (amount > 100) {
            points += (int) (2 * (amount - 100));
            points += 50;
        } else if (amount > 50) {
            points += (int) (amount - 50);
        }
        return points;
    }

    public Map<Long, Map<Month, Integer>> calculateMonthlyRewards(List<Transaction> transactions) {
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getCustomerId,
                        Collectors.groupingBy(
                                t -> t.getDate().getMonth(),
                                Collectors.summingInt(t -> calculatePoints(t.getAmount()))
                        )
                ));
    }
}
