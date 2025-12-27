package Restapi.api.mapperTest;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import restApi.api.dto.TicketDto;
import restApi.api.entity.Ticket;
import restApi.api.mapper.TicketMapper;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class TicketMapperTest {
        @Autowired
        private TicketMapper ticketMapper;

        @Test
        void convertEntityToDtoTest() {
            Ticket entityTicket = new Ticket(1L, 12, 1300);

            TicketDto dtoTicket = ticketMapper.toDto(entityTicket);

            Assertions.assertNotNull(dtoTicket);
            Assertions.assertNotNull(dtoTicket.getId());
            Assertions.assertNotNull(dtoTicket.getSeatNumber());
            Assertions.assertNotNull(dtoTicket.getPrice());

            Assertions.assertEquals(entityTicket.getId(), dtoTicket.getId());
            Assertions.assertEquals(entityTicket.getSeatNumber(), dtoTicket.getSeatNumber());
            Assertions.assertEquals(entityTicket.getPrice(), dtoTicket.getPrice());
        }

        @Test
        void convertDtoToEntityTest() {
            TicketDto dtoTicket = TicketDto
                    .builder()
                    .id(1L)
                    .seatNumber(12)
                    .price(1300)
                    .build();

            Ticket entityTicket = ticketMapper.toEntity(dtoTicket);

            Assertions.assertNotNull(entityTicket);
            Assertions.assertNotNull(entityTicket.getId());
            Assertions.assertNotNull(entityTicket.getSeatNumber());
            Assertions.assertNotNull(entityTicket.getPrice());

            Assertions.assertEquals(dtoTicket.getId(), entityTicket.getId());
            Assertions.assertEquals(dtoTicket.getSeatNumber(), entityTicket.getSeatNumber());
            Assertions.assertEquals(dtoTicket.getPrice(), entityTicket.getPrice());
        }

        @Test
        void convertEntityListToDtoList() {
            List<Ticket> entityList = new ArrayList<>();
            entityList.add(new Ticket(1L, 12, 1300));
            entityList.add(new Ticket(1L, 15, 2300));
            entityList.add(new Ticket(1L, 17, 3300));

            List<TicketDto> dtoList = ticketMapper.toDtoList(entityList);

            Assertions.assertNotNull(dtoList);
            Assertions.assertNotEquals(0, dtoList.size());
            Assertions.assertEquals(entityList.size(), dtoList.size());

            for (int i = 0; i < entityList.size(); i++) {
                Ticket entityTicket = entityList.get(i);
                TicketDto dtoTicket = ticketMapper.toDto(entityTicket);

                Assertions.assertNotNull(dtoTicket);
                Assertions.assertNotNull(dtoTicket.getId());
                Assertions.assertNotNull(dtoTicket.getSeatNumber());
                Assertions.assertNotNull(dtoTicket.getPrice());

                Assertions.assertEquals(entityTicket.getId(), dtoTicket.getId());
                Assertions.assertEquals(entityTicket.getSeatNumber(), dtoTicket.getSeatNumber());
                Assertions.assertEquals(entityTicket.getPrice(), dtoTicket.getPrice());
            }
        }
    }

