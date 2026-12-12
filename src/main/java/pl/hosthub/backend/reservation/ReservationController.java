package pl.hosthub.backend.reservation;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.hosthub.backend.exception.ReservationNotFoundException;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
class ReservationController {

    @GetMapping
    List<ReservationDto> getReservations() {
        return reservationService.getReservations();
    }

    @GetMapping("/{id}")
    ReservationDto getReservation(@PathVariable("id") Long id) {
        return reservationService.getReservationById(id);
    }

    private final ReservationService reservationService;

}
