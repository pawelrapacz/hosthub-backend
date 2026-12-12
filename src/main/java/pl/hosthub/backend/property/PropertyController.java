package pl.hosthub.backend.property;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/properties")
@RequiredArgsConstructor
class PropertyController {

    @GetMapping
    List<PropertyDto> getProperties() {
        return propertyService.getProperties();
    }

    @GetMapping("/{id}")
    PropertyDto getProperty(@PathVariable("id") Long id) {
        return propertyService.getPropertyById(id);
    }

    @PostMapping
    ResponseEntity<PropertyDto> createProperty(@Valid @RequestBody PropertyRequest request) {
        PropertyDto created = propertyService.createProperty(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    PropertyDto updateProperty(@PathVariable("id") Long id, @Valid @RequestBody PropertyRequest request) {
        return propertyService.updateProperty(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteProperty(@PathVariable("id") Long id) {
        propertyService.deleteProperty(id);
    }

    private final PropertyService propertyService;
}
