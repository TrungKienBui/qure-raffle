package org.example.qurerafflesystem.Models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "Gifts")
public class Gift {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GiftId")
    private Long giftId;

    @Column(name = "Content")
    private String content;

    @Column(name = "Quantity")
    private Integer quantity;

    @Column(name = "Remaining")
    private Integer remaining;

    @OneToMany(mappedBy = "gift")
    private List<Member> members;
}
