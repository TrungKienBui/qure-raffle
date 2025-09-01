package org.example.qurerafflesystem.Controllers;

import org.example.qurerafflesystem.Models.Member;
import org.example.qurerafflesystem.Services.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/api/admin")
@Controller
public class AdminController {
    @Autowired
    private MemberService memberService;

    @GetMapping("/view-member-list")
    public String getAdmin(Model model) {
        List<Member> members = memberService.getAllMembers();

        if (members == null || members.isEmpty()) {
            return "admin"; // 204 No Content
        }

        model.addAttribute("members", members);
        return "admin"; // 200 OK + data
    }
}
