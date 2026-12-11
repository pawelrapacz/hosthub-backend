package pl.hosthub.backend.reservation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.ReservationNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
class ReservationService {

    List<ReservationDto> getReservations() {
        return reservarionRepository.findAll().stream().map(reservationMapper::toDto).toList();
    }

    ReservationDto getReservationById(Long id) {
        return reservationMapper.toDto(
                reservarionRepository.findById(id).orElseThrow(() -> new ReservationNotFoundException(id)));
    }

    private final ReservarionRepository reservarionRepository;
    private final ReservationMapper reservationMapper;
}
