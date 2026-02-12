package com.rkt.app.service;

import com.rkt.app.dto.requestDto.ticket.TicketDto;

import java.util.List;
import java.util.Set;

public interface TicketService {
    void addNewTicket(List<String> category);

    List<?> getTicketByRole();

    void updateTicket(TicketDto ticketDto);

    Set<?> getMyTicket();

    void processTicketAction(long ticketId, String action, String token);

    void rejectOldTicket();

    void deleteMyTicket(long ticketId);
}
