package org.example.qurerafflesystem.Models;

import jakarta.persistence.*;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "Members")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MemberId")
    private Long memberId;

    @Column(name = "FullName", length = 250)
    private String fullName;

    @Column(name = "PhoneNumber", length = 20, unique = true)
    private String phoneNumber;

    @Column(name = "Email", length = 254, unique = true)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "GiftId")
    private Gift gift;
}
