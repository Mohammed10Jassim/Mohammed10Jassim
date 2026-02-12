package com.rkt.app.repository;

import com.rkt.app.entity.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface TicketRepository extends JpaRepository<TicketEntity,Long> {

    @Query(value = """
                SELECT t.* 
                FROM ticket t
                JOIN users u
                ON t.user_entity_id = u.id
                WHERE u.manager = ?1 and code=200
            """,nativeQuery = true)
    List<TicketEntity> findALlByManagerId(long id);

    @Query(value = "SELECT *\n" +
            "FROM Ticket\n" +
            "WHERE user_entity_id = ?1",nativeQuery = true)
    List<TicketEntity> findByUser(long id);

    @Query(value = "SELECT *\n" +
            "FROM Ticket\n" +
            "WHERE code=300",nativeQuery = true)
    List<TicketEntity> findAllForAdministrator();

    boolean existsByUserEntity_IdAndCategoryIgnoreCaseAndState(Long id, String category, long state);

    @Query(value = """
            SELECT t.id AS tid, u.email AS email, t.category
            FROM ticket t
            JOIN users u
            ON t.user_entity_id = u.id
            WHERE t.code IN (200, 300) AND t.ticket_raised_on < NOW() - INTERVAL 10 DAY;
            """,nativeQuery = true)
    List<Map<?,?>> getTicketToReject();

    @Modifying
    @Query(value = """
    UPDATE ticket
    SET code = 100 , state = -1 , status = "Cancelled"
    WHERE code IN (200, 300)
    AND ticket_raised_on < NOW() - INTERVAL 10 DAY;
    """, nativeQuery = true)
    void rejectOldTickets();

//    @Query(value = "SELECT *\n" +
//            "FROM Ticket\n" +
//            "WHERE code=300",nativeQuery = true)
//    List<TicketEntity> findAllForDirector();
}
