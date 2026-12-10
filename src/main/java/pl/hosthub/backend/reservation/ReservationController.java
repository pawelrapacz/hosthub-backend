package pl.hosthub.backend.reservation;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    ReservationDTO getReservation(@PathVariable("id") Long id) {
        return reservationService.getReservationById(id);
    }

    private final ReservationService reservationService;

}
