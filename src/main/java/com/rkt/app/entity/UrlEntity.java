package com.rkt.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "url")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UrlEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String url;
    private String type;
    private String username;
    private String password;
    private Boolean status;
}
