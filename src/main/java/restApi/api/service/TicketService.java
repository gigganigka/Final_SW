package restApi.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import restApi.api.dto.TicketDto;
import restApi.api.entity.Ticket;
import restApi.api.mapper.TicketMapper;
import restApi.api.repository.TicketRepository;
import restApi.api.repository.UserRepository;
import restApi.api.repository.MovieRepository;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final TicketMapper ticketMapper;

    public TicketDto addTicket(TicketDto dto) {
        Ticket ticket = ticketMapper.toEntity(dto);

        if (dto.getUserId() != null) {
            ticket.setUser(userRepository.findById(dto.getUserId()).orElse(null));
        }
        if (dto.getMovieId() != null) {
            ticket.setMovie(movieRepository.findById(dto.getMovieId()).orElse(null));
        }

        return ticketMapper.toDto(ticketRepository.save(ticket));
    }

    public TicketDto updateTicket(Long id, TicketDto dto) {
        Ticket ticket = ticketRepository.findById(id)
                .orElse(null);

        ticket.setSeatNumber(dto.getSeatNumber());
        ticket.setPrice(dto.getPrice());

        if (dto.getUserId() != null) {
            ticket.setUser(userRepository.findById(dto.getUserId()).orElse(null));
        }
        if (dto.getMovieId() != null) {
            ticket.setMovie(movieRepository.findById(dto.getMovieId()).orElse(null));
        }

        return ticketMapper.toDto(ticketRepository.save(ticket));
    }

    public boolean deleteTicket(Long id) {
        if (ticketRepository.existsById(id)) {
            ticketRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<TicketDto> getAll() {
        return ticketMapper.toDtoList(ticketRepository.findAll());
    }

    public TicketDto getById(Long id) {
        return ticketRepository.findById(id)
                .map(ticketMapper::toDto)
                .orElse(null);
    }
}