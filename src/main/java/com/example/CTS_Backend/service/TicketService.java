package com.example.CTS_Backend.service;

import com.example.CTS_Backend.entity.Ticket;
import com.example.CTS_Backend.entity.User;
import com.example.CTS_Backend.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public Ticket createTicket(Ticket ticket){
        ticket.setStatus("Open");
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    public Ticket getTicket(Long id){
        return ticketRepository.findById(id).orElseThrow(()->new RuntimeException(("Ticker not found")));
    }

    public List<Ticket> getAllTickets(){
        return ticketRepository.findAll();
    }

    public Ticket updateTicket(Long id, Ticket request){
        Ticket ticket = getTicket(id);
        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setUpdatedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    public void deleteTicket(Long id){
         ticketRepository.deleteById(id);
    }
}
