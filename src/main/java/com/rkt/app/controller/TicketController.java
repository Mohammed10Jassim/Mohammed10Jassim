package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.ticket.TicketDto;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/ticket")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping("/add-ticket")
    public ResponseEntity<?> addNewTicket(@RequestBody()List<String> category){
        ticketService.addNewTicket(category);
        return ResponseEntity.ok("Ticket raised successfully");
    }

//    @PreAuthorize("!hasRole('USER')")
    @GetMapping("/get-ticket")
    public ResponseEntity<?> getTicketByRole(){
        return ResponseEntity.ok(ticketService.getTicketByRole());
    }

    @GetMapping("/get-my-ticket")
    public ResponseEntity<?> getMyTicket(){
        return ResponseEntity.ok(ticketService.getMyTicket());
    }

    @PutMapping("/update-ticket")
    public ResponseEntity<?> updateTicket(@RequestBody() TicketDto ticketDto){
        ticketService.updateTicket(ticketDto);
        return ResponseEntity.ok("Ticket Status updated");
    }

    @GetMapping("/action")
    public ResponseEntity<String> handleEmailAction(
            @RequestParam("ticketId") long ticketId,
            @RequestParam("action") String action,
            @RequestParam("token") String token) {

        // Process the ticket action (approve/reject)
        try {
            ticketService.processTicketAction(ticketId, action, token);
        } catch (GeneralException e) {
            // Return an error message if the token is invalid
            String errorMessage = "You had already took the action on this ticket in past";
            String htmlResponse = """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Ticket Action</title>
                <script>
                    window.onload = function() {
                        alert("%s"); // Show pop-up message
                        window.close(); // Close the browser window
                    };
                </script>
            </head>
            <body>
                <p>If the window does not close automatically, you can close it manually.</p>
            </body>
            </html>
        """.formatted(errorMessage);
            return ResponseEntity.ok().body(htmlResponse);
        }

        // Generate the response HTML with JavaScript for pop-up and auto-close
        String htmlResponse = """
        <!DOCTYPE html>
        <html lang="en">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Ticket Action</title>
            <script>
                window.onload = function() {
                    alert("%s"); // Show pop-up message
                    window.close(); // Close the browser window
                };
            </script>
        </head>
        <body>
            <p>If the window does not close automatically, you can close it manually.</p>
        </body>
        </html>
    """.formatted("approve".equalsIgnoreCase(action) ? "Ticket Approved Successfully!" : "Ticket Rejected Successfully!");

        return ResponseEntity.ok().body(htmlResponse);
    }

    @PutMapping("/delete-my-ticket")
    public ResponseEntity<?> deleteMyTicket(@RequestParam("ticketId") long ticketId) {
//        System.out.println("Aagyi ticket id" + ticketId);
        ticketService.deleteMyTicket(ticketId);
        return ResponseEntity.ok("Ticket status updated to deleted");
    }




}
