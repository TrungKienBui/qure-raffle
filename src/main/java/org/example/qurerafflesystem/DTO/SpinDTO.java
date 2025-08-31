package org.example.qurerafflesystem.DTO;

import lombok.*;
import org.example.qurerafflesystem.Models.Gift;

import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpinDTO {
    private List<GiftDTO> gifts;
    private GiftDTO gift;
    private Boolean isJoined = false;
    private String message;
}