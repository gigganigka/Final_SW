package restApi.api.mapper;

import org.mapstruct.Mapper;
import restApi.api.entity.Ticket;
import restApi.api.dto.TicketDto;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TicketMapper {
    TicketDto toDto(Ticket ticket);
    Ticket toEntity(TicketDto ticketDto);
    List<TicketDto> toDtoList(List<Ticket> ticketList);
}