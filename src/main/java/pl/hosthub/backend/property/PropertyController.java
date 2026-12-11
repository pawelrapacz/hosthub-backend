package pl.hosthub.backend.property;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.hosthub.backend.exception.PropertyNotFoudException;
import pl.hosthub.backend.exception.UserNotFoundException;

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
    ResponseEntity<PropertyDTO> getProperty(@PathVariable("id") Long id) {
        try {
            return ResponseEntity.ok(propertyService.getPropertyById(id));
        } catch (PropertyNotFoudException exception) {
            return ResponseEntity.notFound().build();
        }
    }

    private final PropertyService propertyService;
}
