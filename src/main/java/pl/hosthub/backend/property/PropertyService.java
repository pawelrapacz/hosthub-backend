package pl.hosthub.backend.property;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.PropertyNotFoudException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropertyService {

    PropertyDTO getPropertyById(Long id) {
        return new PropertyDTO(
                propertyRepository.findById(id).orElseThrow(() -> new PropertyNotFoudException(id)));
    }

    List<PropertyDTO> getProperties() {
        return propertyRepository.findAll().stream().map(PropertyDTO::new).toList();
    }

    private final PropertyRepository propertyRepository;

}
