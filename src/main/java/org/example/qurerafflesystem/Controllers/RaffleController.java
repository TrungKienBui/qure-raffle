package org.example.qurerafflesystem.Controllers;

import jakarta.servlet.http.HttpSession;
import org.example.qurerafflesystem.DTO.GiftDTO;
import org.example.qurerafflesystem.DTO.SpinDTO;
import org.example.qurerafflesystem.Models.Gift;
import org.example.qurerafflesystem.Models.Member;
import org.example.qurerafflesystem.Services.GiftService;
import org.example.qurerafflesystem.Services.MemberService;
import org.example.qurerafflesystem.Services.RaffleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

@Controller
public class RaffleController {
    @Autowired
    private MemberService memberService;

    @Autowired
    private GiftService giftService;

    @Autowired
    private RaffleService raffleService;

    @PostMapping("/api/check-member")
    public ResponseEntity<String> checkMember(@RequestBody Map<String, String> requestData, HttpSession session) {
        String fullname = requestData.get("fullname").trim();
        String phone = requestData.get("phone").trim();
        String email = requestData.get("email").trim();

        // Validate server-side
        if(fullname.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Họ và tên không hợp lệ");
        }

        if(!phone.matches("\\d{10,15}")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Số điện thoại không hợp lệ");
        }

        if(!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email không hợp lệ");
        }

        if(memberService.isExistByEmailOrPhone(email, phone)) {
            return ResponseEntity.ok("Hãy kiểm tra quà tặng trong email");
        }
        Member member = new Member();
        member.setFullName(fullname);
        member.setEmail(email);
        member.setPhoneNumber(phone);
        session.setAttribute("memberLogin", member);

        return ResponseEntity.ok("");
    }

    @ResponseBody
    @GetMapping("/api/spin")
    public SpinDTO getSpin(HttpSession session) {
        Member savedMember = (Member) session.getAttribute("memberLogin");
        if (savedMember == null) {
            return null;
        }
        SpinDTO spinDTO = new SpinDTO();
//        if (savedMember.getGift() != null) {
//            spinDTO.setIsJoined(true);
//            return spinDTO;
//        }

        try {
            Member saved = raffleService.processRaffle(savedMember.getFullName(), savedMember.getPhoneNumber(), savedMember.getEmail());
            spinDTO.setGifts(giftService.getAll());
            GiftDTO giftDTO = new GiftDTO();
            giftDTO.setGiftId(saved.getGift().getGiftId());
            giftDTO.setContent(saved.getGift().getContent());
            giftDTO.setQuantity(saved.getGift().getQuantity());
            giftDTO.setRemaining(saved.getGift().getRemaining());
            spinDTO.setGift(giftDTO);
            spinDTO.setMessage("Chúc mừng bạn đã nhận được phần quà là\n" + saved.getGift().getContent() + "\n Hãy kiểm tra trong Email " + saved.getEmail());
        } catch (Exception e) {
            spinDTO.setMessage(e.getMessage());
        }
        return spinDTO;
    }

    @ResponseBody
    @GetMapping("/api/show-spin")
    public List<GiftDTO> showSpin(Model model) {
        return giftService.getAll();
    }

    @GetMapping("/")
    public String getIndex(Model model) {
        if (giftService.isEmptyStore()) {
            model.addAttribute("error", "HIỆN TẠI ĐÃ HẾT LƯỢT NHẬN QUÀ!");
        }
        return "index";
    }
}
