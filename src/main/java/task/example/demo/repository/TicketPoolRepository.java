package task.example.demo.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import task.example.demo.entity.TicketPool;

import java.util.Optional;

@Repository
public interface TicketPoolRepository extends JpaRepository<TicketPool, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from TicketPool  p where p.id = :id ")
    Optional<TicketPool> findByIdWithLock(@Param("id") Long id);
}
