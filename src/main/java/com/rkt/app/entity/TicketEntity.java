package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "ticket")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String Status;
    private String category;
    private long code;
    private long state;
    private String remark;
    private LocalDate ticketRaisedOn;
    @Column(name = "action_token")
    private String actionToken; // Unique token for email link validation

    @ManyToOne
    @JoinColumn
    @JsonIgnore
    private UserEntity userEntity;

}
