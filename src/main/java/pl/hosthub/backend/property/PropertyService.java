package pl.hosthub.backend.property;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.PropertyNotFoudException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropertyService {

    PropertyDto getPropertyById(Long id) {
        return propertyMapper.toDto(
                propertyRepository.findById(id).orElseThrow(() -> new PropertyNotFoudException(id)));
    }

    List<PropertyDto> getProperties() {
        return propertyRepository.findAll().stream().map(propertyMapper::toDto).toList();
    }

    private final PropertyRepository propertyRepository;
    private final PropertyMapper propertyMapper;
}
