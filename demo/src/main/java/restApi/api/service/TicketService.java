package restApi.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import restApi.api.dto.TicketDto;
import restApi.api.entity.Ticket;
import restApi.api.mapper.TicketMapper;
import restApi.api.repository.TicketRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;

    public List<TicketDto> getAll() {
        return ticketMapper.toDtoList(ticketRepository.findAll());
    }

    public TicketDto getById(Long id) {
        return ticketRepository.findById(id)
                .map(ticketMapper::toDto)
                .orElse(null);
    }

    public void addTicket(TicketDto ticketDto) {
        Ticket ticket = ticketMapper.toEntity(ticketDto);
        ticketRepository.save(ticket);
    }

    public void updateTicket(Long id, TicketDto ticketDto) {
        Ticket updateTicket = ticketRepository.findById(id)
                .orElse(null);

        updateTicket.setSeatNumber(ticketDto.getSeatNumber());
        updateTicket.setPrice(ticketDto.getPrice());

        ticketRepository.save(updateTicket);
    }

    public void deleteTicket(Long id) {
         ticketRepository.deleteById(id);
    }
}
