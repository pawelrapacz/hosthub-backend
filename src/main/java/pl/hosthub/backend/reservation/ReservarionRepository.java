package pl.hosthub.backend.reservation;

import org.springframework.data.jpa.repository.JpaRepository;

interface ReservarionRepository extends JpaRepository<Reservation, Long> {
}
