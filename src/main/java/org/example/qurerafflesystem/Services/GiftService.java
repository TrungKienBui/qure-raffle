package org.example.qurerafflesystem.Services;

import jakarta.transaction.Transactional;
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

    @Transactional
    public Gift getRandomGift() {

        List<Gift> gifts = giftRepository.findAll().stream()
                .filter(g -> g.getRemaining() != null && g.getRemaining() > 0)
                .toList();

        if (gifts.isEmpty()) {
            return null;
        }

        int totalRemaining = gifts.stream().mapToInt(Gift::getRemaining).sum();
        int r = new Random().nextInt(totalRemaining) + 1;

        int cumulative = 0;
        for (Gift g : gifts) {
            cumulative += g.getRemaining();
            if (r <= cumulative) {
                g.setRemaining(g.getRemaining() - 1);
                giftRepository.save(g);
                return g;
            }
        }

        return null;
    }
}
