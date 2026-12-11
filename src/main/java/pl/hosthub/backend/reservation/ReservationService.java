package pl.hosthub.backend.reservation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.ReservationNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
class ReservationService {

    List<ReservationDto> getReservations() {
        return reservarionRepository.findAll().stream().map(ReservationDto::new).toList();
    }

    ReservationDto getReservationById(Long id) {
        return new ReservationDto(
                reservarionRepository.findById(id).orElseThrow(() -> new ReservationNotFoundException(id)));
    }

    private final ReservarionRepository reservarionRepository;

}
