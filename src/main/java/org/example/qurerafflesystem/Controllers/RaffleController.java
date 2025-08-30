package org.example.qurerafflesystem.Controllers;

import org.example.qurerafflesystem.Services.MemberService;
import org.example.qurerafflesystem.Services.RaffleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;

@Controller
public class RaffleController {
    @Autowired
    private MemberService memberService;

    @Autowired
    private RaffleService raffleService;

    @PostMapping("/api/check-member")
    public ResponseEntity<String> checkMember(@RequestBody Map<String, String> requestData) {
        String fullname = requestData.get("fullname");
        String phone = requestData.get("phone");
        String email = requestData.get("email");

        // Validate server-side
        if(fullname == null || fullname.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Họ và tên không hợp lệ");
        }

        if(phone == null || !phone.matches("\\d{10,15}")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Số điện thoại không hợp lệ");
        }

        if(email == null || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email không hợp lệ");
        }

        if(memberService.isExistByEmailOrPhone(email, phone)) {
            return ResponseEntity.ok("Bạn đã nhận quà!");
        }

        try {
            raffleService.processRaffle(fullname, phone, email);
            return ResponseEntity.ok("Thông tin đã được gửi thành công!");
        } catch (Exception e) {
            return ResponseEntity.ok(e.getMessage());
        }
    }

    @GetMapping("/")
    public String getIndex() {
        return "/index";
    }
}
