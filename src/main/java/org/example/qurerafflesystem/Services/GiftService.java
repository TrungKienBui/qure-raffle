package org.example.qurerafflesystem.Services;

import org.example.qurerafflesystem.DTO.GiftDTO;
import org.example.qurerafflesystem.Models.Gift;
import org.example.qurerafflesystem.Repositories.GiftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class GiftService {
    @Autowired
    private GiftRepository giftRepository;

    public List<GiftDTO> getAll() {
        List<Gift> l = giftRepository.findAll().stream().filter(g -> g.getRemaining() > 0).toList();
        List<GiftDTO> dtos = new ArrayList<>();
        for (Gift g : l) {
            GiftDTO dto = new GiftDTO();
            dto.setGiftId(g.getGiftId());
            dto.setContent(g.getContent());
            dto.setQuantity(g.getQuantity());
            dto.setRemaining(g.getRemaining());
            dtos.add(dto);
        }
        return dtos;
    }

    public Boolean isEmptyStore() {
        List<Gift> l = giftRepository.findAll().stream().filter(g -> g.getRemaining() > 0).toList();
        return l.isEmpty();
    }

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
