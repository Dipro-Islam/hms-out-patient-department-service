package co.egen.somch.opd.service;

import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.repository.TicketRepository;
import com.querydsl.jpa.impl.JPAQuery;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TicketService {
    
    private final EntityManager entityManager;
    private final TicketRepository ticketRepository;
    
    @Autowired
    public TicketService(EntityManager entityManager,
                         TicketRepository ticketRepository) {
        this.entityManager = entityManager;
        this.ticketRepository = ticketRepository;
    }
    
    public Ticket saveTicket(TicketDto ticketDto) {
        return ticketRepository.save(new ModelMapper().map(ticketDto, Ticket.class));
    }
    
    public List<TicketDto> getAllTicketList() {
        return ticketRepository.findAll().stream()
            .map(ticket -> new ModelMapper().map(ticket, TicketDto.class))
            .collect(Collectors.toList());
    }
    
    public Page<TicketDto> getAllTicketPage(int page, int size) {
        final QTicket ticket = QTicket.ticket;
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
        query.from(ticket)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset());
        List<TicketDto> ticketDtoList=query.fetch().stream()
            .map(t -> new ModelMapper().map(t, TicketDto.class))
            .collect(Collectors.toList());
        return new PageImpl<TicketDto>(ticketDtoList, pageable, query.fetchCount()) ;
    }
	

}
