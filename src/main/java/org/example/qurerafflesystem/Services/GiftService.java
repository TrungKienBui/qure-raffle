package org.example.qurerafflesystem.Services;

import org.example.qurerafflesystem.Models.Gift;
import org.example.qurerafflesystem.Repositories.GiftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class GiftService {
    @Autowired
    private GiftRepository giftRepository;

    public Gift getRandomGift(){
        // Lấy tất cả gift còn quantity > 0
        List<Gift> gifts = giftRepository.findAll().stream()
                .filter(g -> g.getQuantity() > 0)
                .toList();

        if (gifts.isEmpty()) {
            return null; // hết gift
        }

        // Tính tổng quantity ban đầu
        int totalQuantity = gifts.stream().mapToInt(Gift::getQuantity).sum();

        // Sinh số ngẫu nhiên từ 1 đến totalQuantity
        int r = new Random().nextInt(totalQuantity) + 1;

        int cumulative = 0;
        for (Gift g : gifts) {
            cumulative += g.getQuantity(); // dùng quantity để tính tỷ lệ
            if (r <= cumulative) {
                // Giảm remaining nếu bạn muốn track
                if (g.getRemaining() != null && g.getRemaining() > 0) {
                    g.setRemaining(g.getRemaining() - 1);
                    giftRepository.save(g); // lưu lại remaining
                }
                return g;
            }
        }

        return null; // không nên xảy ra
    }
}
