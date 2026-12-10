package pl.hosthub.backend.property;

import org.springframework.data.jpa.repository.JpaRepository;

interface PropertyRepository extends JpaRepository<Property, Long> {
}
