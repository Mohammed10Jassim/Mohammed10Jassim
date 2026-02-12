package com.rkt.app.dto.requestDto.ticket;

import com.rkt.app.entity.UserEntity;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TicketDto {

    private long id;
    private LocalDate ticketRaisedOn;
    private String ticketId;
    @NotBlank
    private String status;
    @NotBlank
    private String category;
    @NotBlank
    private long code;
    private long state;
    private long userId;
    private String userName;
    private String remark;
    private String token;
//    private UserEntity userEntity;

}
