package pl.hosthub.backend.reservation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.ReservationNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
class ReservationService {

    List<ReservationDto> getReservations() {
        return reservationRepository.findAll().stream().map(reservationMapper::toDto).toList();
    }

    ReservationDto getReservationById(Long id) {
        return reservationMapper.toDto(
                reservationRepository.findById(id).orElseThrow(() -> new ReservationNotFoundException(id)));
    }

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
}
