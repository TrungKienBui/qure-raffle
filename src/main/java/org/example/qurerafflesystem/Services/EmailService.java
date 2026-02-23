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

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendGiftNotification(String toEmail, String fullname, Gift gift) throws MessagingException {
//        ZonedDateTime nowVN = ZonedDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh"));
//        LocalDateTime localNowVN = nowVN.toLocalDateTime();
//
//        LocalDate expire = localNowVN.toLocalDate().plusDays(30);
//
//        // Tạo formatter
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//
//        // Format ngày
//        String expireStr = expire.format(formatter);

        String subject = "QURE CLINIC thông báo trúng thưởng";
        String htmlContent =
                "<!DOCTYPE html>" +
                        "<html lang=\"vi\">" +
                        "<head>" +
                        "  <meta charset=\"UTF-8\">" +
                        "  <title>Chúc mừng bạn trúng thưởng!</title>" +
                        "</head>" +
                        "<body style=\"margin:0; padding:0; background-color:#f5f5f5; font-family: Arial, sans-serif;\">" +

                        "<div style='margin-bottom:20px;'>\n" +
                        "        <img src='https://scontent.fsgn2-5.fna.fbcdn.net/v/t39.30808-6/535269369_695310463564290_4497179767318119092_n.jpg?_nc_cat=104&ccb=1-7&_nc_sid=cc71e4&_nc_ohc=cY6ZpMESAxwQ7kNvwF2Zt2T&_nc_oc=AdkiUj2NMR9Mw2ebAEQ5hjxSKM0kFMnRX8XKD-alXGkxZdlv9qdN1gD4RdDJUVbwb0E&_nc_zt=23&_nc_ht=scontent.fsgn2-5.fna&_nc_gid=whNgjuCN59p1aJ1naHS_zg&oh=00_AfW2imJnocWcUS2lIF_sdjA0yJpkAyDEm_aMyDAQhktm9A&oe=68BA63A8' alt='QURE Clinic Banner' style='max-width:100%; border-radius: 10px;'>\n" +
                        "    </div>"+

                        "  <div style=\"max-width:600px; margin:auto; background:#ffffff; border-radius:12px; overflow:hidden; box-shadow:0 4px 12px rgba(0,0,0,0.1);\">" +

                        "    <div style=\"background:#e6ded3; padding:20px; text-align:center; color:#333;\">" +
                        "      <h1 style=\"margin:0; font-size:26px; line-height:1.4;\">🎉 CHÚC MỪNG 🎉</h1>" + "<h1 style=\"margin:0; font-size:28px; font-weight:bold; margin-top:5px;\">" + fullname + "!</h1>" +
                        "    </div>" +

                        "    <div style=\"padding:30px; text-align:center; color:#333; background-color:#faf9f7;\">" +
                        "      <p style=\"font-size:18px; margin-bottom:15px;\">" +
                        "        Xin chúc mừng bạn đã may mắn nhận được phần quà từ chương trình<br><strong>Vòng quay may mắn</strong>!" +
                        "      </p>" +

                        "      <h2 style=\"color:#b85c38; margin:20px 0;\">🎁 " + gift.getContent() + "</h2>" +

                        "      <p style=\"font-size:16px; margin:5px 0;\">Số lượng: <strong>1</strong></p>" +
                        "      <p style=\"font-size:16px; margin:5px 0;\">Thời hạn sử dụng: <strong>25/03/2026</strong></p>" +

                        "      <hr style=\"margin:30px 0; border:0; border-top:1px solid #ddd;\">" +

                        "      <p style=\"font-size:16px; color:#555; margin-bottom:20px;\">" +
                        "        🌟 Hãy tận hưởng phần quà này và đừng quên tiếp tục tham gia các chương trình sau để có cơ hội nhận thêm nhiều bất ngờ khác!" +
                        "      </p>" +

                        "      <div style=\"margin-top:25px; text-align:center;\">" +
                        "        <a href=\"https://www.facebook.com/PKQure.Clinic\" target=\"_blank\" style=\"margin:0 10px; display:inline-block; vertical-align:middle;\">" +
                        "          <img src=\"https://cdn-icons-png.flaticon.com/512/1384/1384005.png\" alt=\"Facebook\" width=\"36\" height=\"36\" style=\"display:block;\">" +
                        "        </a>" +
                        "        <a href=\"tiktok.com/@qure.clinic\" target=\"_blank\" style=\"margin:0 10px; display:inline-block; vertical-align:middle;\">" +
                        "          <img src=\"https://cdn-icons-png.flaticon.com/512/3046/3046126.png\" alt=\"TikTok\" width=\"36\" height=\"36\" style=\"display:block;\">" +
                        "        </a>" +
                        "        <a href=\"https://maps.app.goo.gl/75hGgFshjSy5tM9v7\" target=\"_blank\" style=\"margin: 0 10px; text-decoration: none;\">\n" +
                        "          <img src=\"https://cdn-icons-png.flaticon.com/512/684/684908.png\" alt=\"Google Maps\" width=\"32\" height=\"32\" style=\"vertical-align: middle;\">\n" +
                        "        </a>"+
                        "      </div>" +

                        "      <p style=\"margin-top:30px; font-size:14px; color:#777;\">" +
                        "        Cảm ơn bạn đã luôn đồng hành cùng chúng tôi. Chúc bạn một ngày tràn đầy may mắn và niềm vui! 🍀" +
                        "      </p>" +
                        "    </div>" +

                        "    <div style=\"background:#e6ded3; padding:20px; text-align:center; font-size:13px; color:#333; line-height:1.6;\">" +
                        "      <strong>Phòng khám chuyên khoa Da liễu QURE CLINIC</strong><br>" +
                        "      <strong>440 Nguyễn Văn Cừ, P.Cái Khế, TP.Cần Thơ</strong><br>" +
                        "      <strong>Hotline: 0869 798 856</strong><br>" +
                        "      ThS. BSNT Nguyễn Thị Lệ Quyên<br>" +
                        "      Khám và điều trị bệnh Da người lớn và trẻ em, bệnh lây truyền qua đường tình dục<br>" +
                        "      Thẩm mỹ Nội khoa: Meso, Botox, Filler, Laser, đốt điện...<br>" +
                        "      Cung cấp sỉ và lẻ Dược mỹ phẩm" +
                        "    </div>" +
                        "  </div>" +
                        "</body>" +
                        "</html>";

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
