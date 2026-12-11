package pl.hosthub.backend.reservation;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.hosthub.backend.exception.ReservationNotFoundException;
import pl.hosthub.backend.exception.UserNotFoundException;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
class ReservationController {

    @GetMapping
    List<ReservationDTO> getReservations() {
        return reservationService.getReservations();
    }

    @GetMapping("/{id}")
    ResponseEntity<ReservationDTO> getReservation(@PathVariable("id") Long id) {
        try {
            return ResponseEntity.ok(reservationService.getReservationById(id));
        } catch (ReservationNotFoundException exception) {
            return ResponseEntity.notFound().build();
        }
    }

    private final ReservationService reservationService;

}
