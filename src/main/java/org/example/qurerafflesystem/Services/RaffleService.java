package org.example.qurerafflesystem.Services;

import jakarta.transaction.Transactional;
import org.example.qurerafflesystem.Models.Gift;
import org.example.qurerafflesystem.Models.Member;
import org.springframework.stereotype.Service;

@Service
public class RaffleService {
    private final MemberService memberService;
    private final GiftService giftService;
    private final EmailService emailService;

    public RaffleService(MemberService memberService, GiftService giftService, EmailService emailService) {
        this.memberService = memberService;
        this.giftService = giftService;
        this.emailService = emailService;
    }

    @Transactional()
    public Member processRaffle(String fullname, String phone, String email) throws Exception {
        Member m = new Member();
        m.setFullName(fullname);
        m.setEmail(email);
        m.setPhoneNumber(phone);

        Member saved = memberService.save(m);
        if (saved == null) {
            throw new Exception("Không lưu được thông tin member!");
        }

        Gift g = giftService.getRandomGift();
        if (g == null) {
            throw new Exception("Hết quà tặng");
        }
        saved.setGift(g);
        saved = memberService.save(saved);
        if (saved == null) {
            throw new Exception("Không lưu được gift cho member!");
        }

        // Gửi email
        try {
            emailService.sendGiftNotification(saved.getEmail(), saved.getFullName(), saved.getGift());
            return saved;
        } catch (Exception e) {
            // Nếu gửi mail thất bại → ném exception để rollback DB
            throw new Exception("Gửi email thất bại, rollback DB!", e);
        }
    }
}
