package pl.hosthub.backend;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.hosthub.backend.db.Property;
import pl.hosthub.backend.db.PropertyRepository;

import java.util.List;

@RestController
@RequestMapping("/api/property")
@RequiredArgsConstructor
public class PropertyController {

    @GetMapping("/all")
    public List<Property> getAll() {
        return propertyRepository.findAll();
    }

    private final PropertyRepository propertyRepository;
}
