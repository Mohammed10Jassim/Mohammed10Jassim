package com.rkt.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mail_template")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class MailTemplateEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String subject;
    @Column(columnDefinition = "text")
    private String content;
    private String fromEmail;
    private String toEmail;
    private String cc;
    private long code;
    private boolean scheduler;
}
