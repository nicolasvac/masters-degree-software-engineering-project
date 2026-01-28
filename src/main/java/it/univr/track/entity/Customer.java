package it.univr.track.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Setter
@Getter
public class Customer extends AbstractEntity {

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String address;

    private String city;

    private String telephoneNumber;

    private String email;

    public Customer(String name, String address, String city, String telephoneNumber, String email) {
        this.name = name;
        this.address = address;
        this.city = city;
        this.telephoneNumber = telephoneNumber;
        this.email = email;
    }
}
