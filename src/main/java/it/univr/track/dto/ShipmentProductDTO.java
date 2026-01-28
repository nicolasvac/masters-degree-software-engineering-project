package it.univr.track.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentProductDTO {
    private ProductDTO product;
    private Integer quantity;
}
