package com.example.CTS_Backend.repository;

import com.example.CTS_Backend.entity.Ticket;
import com.example.CTS_Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByCreatedBy(User user);
}
