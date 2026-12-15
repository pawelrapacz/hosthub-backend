package pl.hosthub.backend.reservation;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservarionRepository extends JpaRepository<Reservation, Long> {
    Reservation findByUserId(Long id);
}
