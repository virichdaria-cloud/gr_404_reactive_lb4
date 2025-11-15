package ua.com.reactive.gr_404_reactive.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("rooms")
public class Room {

    @Id
    private Long id;

    @Column("room_number")
    private String roomNumber;

    @Column("number_of_beds")
    private int numberOfBeds;

    @Column("apartment_class")
    private ApartmentClass apartmentClass;

    @Column("is_available")
    private boolean isAvailable;

    @Column("price_per_night")
    private BigDecimal pricePerNight;
}