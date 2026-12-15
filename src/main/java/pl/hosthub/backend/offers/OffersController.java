package pl.hosthub.backend.offers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/offers")
@RequiredArgsConstructor
public class OffersController {

    @GetMapping
    List<OfferDto> getOffers() {
        return offersService.getOffers();
    }

    @GetMapping("/{id}")
    OfferDto getOfferById(@PathVariable Long id) {
        return offersService.getOfferById(id);
    }

    private final OffersService offersService;
}
