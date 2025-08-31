package org.example.qurerafflesystem.DTO;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GiftDTO {
    private Long giftId;
    private String content;
    private Integer quantity;
    private Integer remaining;
}
