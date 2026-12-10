package pl.hosthub.backend.property;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "properties")
public class Property {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    @Column
    private String equipment;

    @Column
    private String cleaningChecklist;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal basePrice;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private Short maxGuests;

    @Column
    private Short roomCount;

    @Column(nullable = false)
    private Short minNights;

    @Column
    private Short maxNights;

    @Column(nullable = false)
    @ColumnDefault(value = "true")
    private Boolean active;

}
