package pl.hosthub.backend.property;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
class PropertyController {

    @GetMapping("/properties")
    List<PropertyDTO> getProperties() {
        return propertyService.getProperties();
    }

    @GetMapping("/property/{id}")
    PropertyDTO getProperty(@PathVariable("id") Long id) {
        return propertyService.getPropertyById(id);
    }

    private final PropertyService propertyService;
}
