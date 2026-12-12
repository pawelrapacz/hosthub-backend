package pl.hosthub.backend.property;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.hosthub.backend.exception.PropertyNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropertyService {

    PropertyDto getPropertyById(Long id) {
        return propertyMapper.toDto(findProperty(id));
    }

    List<PropertyDto> getProperties() {
        return propertyRepository.findAll().stream().map(propertyMapper::toDto).toList();
    }

    @Transactional
    PropertyDto createProperty(PropertyRequest request) {
        Property property = propertyMapper.toEntity(request);
        return propertyMapper.toDto(propertyRepository.save(property));
    }

    @Transactional
    PropertyDto updateProperty(Long id, PropertyRequest request) {
        Property property = findProperty(id);
        propertyMapper.updateEntity(request, property);
        // encja jest zarządzana, więc Hibernate sam zapisze zmiany przy commicie
        return propertyMapper.toDto(property);
    }

    @Transactional
    void deleteProperty(Long id) {
        propertyRepository.delete(findProperty(id));
    }

    private Property findProperty(Long id) {
        return propertyRepository.findById(id).orElseThrow(() -> new PropertyNotFoundException(id));
    }

    private final PropertyRepository propertyRepository;
    private final PropertyMapper propertyMapper;
}
