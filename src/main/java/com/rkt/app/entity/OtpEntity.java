package com.rkt.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "otp")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OtpEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String otp;
    private long generatedAt;
    @OneToOne
    @JoinColumn
    private UserEntity userEntity;
}
