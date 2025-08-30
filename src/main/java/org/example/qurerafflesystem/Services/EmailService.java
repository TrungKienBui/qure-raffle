package org.example.qurerafflesystem.Services;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.example.qurerafflesystem.Models.Gift;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSendException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendGiftNotification(String toEmail, String fullname, Gift gift) throws MessagingException {
        ZonedDateTime nowVN = ZonedDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh"));
        LocalDateTime localNowVN = nowVN.toLocalDateTime();

        LocalDate expire = localNowVN.toLocalDate().plusDays(30);

        // Tạo formatter
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Format ngày
        String expireStr = expire.format(formatter);

        String subject = "Phòng khám chuyên khoa da liễu QURE - Thông báo trúng thưởng!";
        String htmlContent = "<div style=\"font-family: Arial, sans-serif; color: #333; max-width: 600px; margin: auto; padding: 20px; border: 1px solid #ddd; border-radius: 10px; background-color: #f9f9f9; text-align: center;\">" +
                "<h2 style=\"color: #4CAF50;\">🎉 Xin chào " + fullname + "!</h2>" +
                "<p>Bạn đã trúng món quà:</p>" +
                "<h3 style=\"color: #FF5722;\">" + gift.getContent() + "</h3>" +
                "<p>Số lượng: <strong>1</strong></p>" +
                "<p>Thời hạn sử dụng: <strong>" + expireStr + "</strong></p>" +
                "<hr style=\"margin: 20px 0;\">" +
                "<p style=\"color: #555;\">Cảm ơn bạn đã tham gia chương trình!</p>" +
                "</div>";

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setTo(toEmail);
        helper.setSubject(subject);
        helper.setText(htmlContent, true); // true = gửi HTML

        try {
            mailSender.send(message);
        } catch (MailSendException e) {
            System.out.println("Gửi mail thất bại!");

            // Lấy thông tin từng recipient
            if (e.getFailedMessages() != null) {
                e.getFailedMessages().forEach((msg, ex) -> {
                    System.out.println("Recipient: " + ((SimpleMailMessage) msg).getTo()[0]);
                    System.out.println("Error: " + ex.getMessage());
                });
            } else {
                // Nếu không có failedMessages
                System.out.println(e.getMessage());
            }
        }

    }
}
