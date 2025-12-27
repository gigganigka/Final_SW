package Restapi.api.serviceTest;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import restApi.api.dto.TicketDto;
import restApi.api.service.TicketService;

import java.util.List;

@SpringBootTest
@Transactional
public class TicketServiceTest {

    @Autowired
    private TicketService ticketService;

    @Test
    void getAllTest() {
        TicketDto ticket = new TicketDto();
        ticket.setSeatNumber(1);
        ticket.setPrice(100);
        ticketService.addTicket(ticket);

        List<TicketDto> ticketDtos = ticketService.getAll();
        Assertions.assertNotNull(ticketDtos);
        Assertions.assertFalse(ticketDtos.isEmpty());
    }

    @Test
    void getByIdTest() {
        TicketDto ticket = new TicketDto();
        ticket.setSeatNumber(10);
        ticket.setPrice(500);
        TicketDto saved = ticketService.addTicket(ticket);

        TicketDto found = ticketService.getById(saved.getId());
        Assertions.assertNotNull(found);
        Assertions.assertEquals(saved.getId(), found.getId());

        Assertions.assertNull(ticketService.getById(-1L));
    }

    @Test
    void addTest() {
        TicketDto ticket = new TicketDto();
        ticket.setSeatNumber(17);
        ticket.setPrice(2000);

        TicketDto createdTicket = ticketService.addTicket(ticket);

        Assertions.assertNotNull(createdTicket);
        Assertions.assertNotNull(createdTicket.getId());
        Assertions.assertEquals(ticket.getSeatNumber(), createdTicket.getSeatNumber());
        Assertions.assertEquals(ticket.getPrice(), createdTicket.getPrice());
    }

    @Test
    void updateTest() {
        TicketDto ticket = new TicketDto();
        ticket.setSeatNumber(1);
        ticket.setPrice(100);
        TicketDto saved = ticketService.addTicket(ticket);

        TicketDto updateDto = TicketDto.builder()
                .id(saved.getId())
                .seatNumber(99)
                .price(999)
                .build();

        TicketDto updated = ticketService.updateTicket(saved.getId(), updateDto);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals(99, updated.getSeatNumber());
        Assertions.assertEquals(999, updated.getPrice());
    }

    @Test
    void deleteTest() {
        TicketDto ticket = new TicketDto();
        ticket.setSeatNumber(50);
        TicketDto saved = ticketService.addTicket(ticket);

        boolean deleted = ticketService.deleteTicket(saved.getId());
        Assertions.assertTrue(deleted);
        Assertions.assertNull(ticketService.getById(saved.getId()));
    }
}