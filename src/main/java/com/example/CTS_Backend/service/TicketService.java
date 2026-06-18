package com.example.CTS_Backend.service;

import com.example.CTS_Backend.entity.Ticket;
import com.example.CTS_Backend.entity.TicketStatus;
import com.example.CTS_Backend.entity.User;
import com.example.CTS_Backend.repository.TicketRepository;
import com.example.CTS_Backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;
    @Autowired
    private UserRepository userRepository;

    public Ticket createTicket(Ticket ticket) {
        ticket.setStatus("OPEN");
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        ticket.setCreatedBy(user);
        return ticketRepository.save(ticket);


    }

    public Ticket getTicket(Long id) {
        return ticketRepository.findById(id).orElseThrow(() -> new RuntimeException(("Ticker not found")));
    }

    public List<Ticket> getMyTicket(String email) {
        System.out.println("Email received: " + email);
        User user = userRepository.findByEmail(email).orElseThrow();
        return ticketRepository.findByCreatedBy(user);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Ticket updateTicket(Long id, Ticket request) {
        Ticket ticket = getTicket(id);
        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setUpdatedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}
