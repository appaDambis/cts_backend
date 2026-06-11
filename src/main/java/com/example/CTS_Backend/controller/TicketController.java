package com.example.CTS_Backend.controller;

import com.example.CTS_Backend.entity.Ticket;
import com.example.CTS_Backend.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @GetMapping
    public List<Ticket> getAllTickets(){
        return ticketService.getAllTickets();
    }

    @GetMapping("/{id}")
    public Ticket getTicket(@PathVariable Long id){
        return ticketService.getTicket(id);
    }

    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket){
        return ticketService.createTicket(ticket);
    }

    @PutMapping("/{id}")
    public Ticket updateTicket(@PathVariable Long id,@RequestBody Ticket ticket){
        return ticketService.updateTicket(id,ticket);
    }

    @DeleteMapping("/{id}")
    public void deleteTicket(@PathVariable Long id){
         ticketService.deleteTicket(id);
    }

}
