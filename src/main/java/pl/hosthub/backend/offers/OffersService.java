package pl.hosthub.backend.offers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.PropertyNotFoundException;
import pl.hosthub.backend.property.PropertyMapper;
import pl.hosthub.backend.property.PropertyRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OffersService {

    List<OfferDto> getOffers() {
        return propertyRepository.findAllByActiveTrue().stream().map(propertyMapper::toOfferDto).toList();
    }

    OfferDto getOfferById(Long id) {
        return propertyMapper.toOfferDto(propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException(id)));
    }

    private final PropertyMapper propertyMapper;
    private final PropertyRepository propertyRepository;
}
