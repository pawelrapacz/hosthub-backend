package pl.hosthub.backend.reservation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.ReservationNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
class ReservationService {

    List<ReservationDTO> getReservations() {
        return reservarionRepository.findAll().stream().map(ReservationDTO::new).toList();
    }

    ReservationDTO getReservationById(Long id) {
        return new ReservationDTO(
                reservarionRepository.findById(id).orElseThrow(() -> new ReservationNotFoundException(id)));
    }

    private final ReservarionRepository reservarionRepository;

}
