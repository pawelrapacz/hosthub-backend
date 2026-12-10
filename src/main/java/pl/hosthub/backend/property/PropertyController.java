package pl.hosthub.backend.property;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/properties")
@RequiredArgsConstructor
class PropertyController {

    @GetMapping
    List<PropertyDTO> getProperties() {
        return propertyService.getProperties();
    }

    @GetMapping("/{id}")
    PropertyDTO getProperty(@PathVariable("id") Long id) {
        return propertyService.getPropertyById(id);
    }

    private final PropertyService propertyService;
}
