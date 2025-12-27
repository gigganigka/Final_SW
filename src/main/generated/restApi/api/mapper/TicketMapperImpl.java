package restApi.api.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import restApi.api.dto.TicketDto;
import restApi.api.entity.Ticket;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-27T13:49:52+0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class TicketMapperImpl implements TicketMapper {

    @Override
    public TicketDto toDto(Ticket ticket) {
        if ( ticket == null ) {
            return null;
        }

        TicketDto.TicketDtoBuilder ticketDto = TicketDto.builder();

        ticketDto.id( ticket.getId() );
        ticketDto.seatNumber( ticket.getSeatNumber() );
        ticketDto.price( ticket.getPrice() );

        return ticketDto.build();
    }

    @Override
    public Ticket toEntity(TicketDto ticketDto) {
        if ( ticketDto == null ) {
            return null;
        }

        Ticket ticket = new Ticket();

        ticket.setId( ticketDto.getId() );
        ticket.setSeatNumber( ticketDto.getSeatNumber() );
        ticket.setPrice( ticketDto.getPrice() );

        return ticket;
    }

    @Override
    public List<TicketDto> toDtoList(List<Ticket> ticketList) {
        if ( ticketList == null ) {
            return null;
        }

        List<TicketDto> list = new ArrayList<TicketDto>( ticketList.size() );
        for ( Ticket ticket : ticketList ) {
            list.add( toDto( ticket ) );
        }

        return list;
    }
}
