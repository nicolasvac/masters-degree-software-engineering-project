package it.univr.track.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentDTO {

    @NotNull(message = "customerId è obbligatorio")
    @Positive(message = "customerId deve essere un numero positivo")
    private Long customerId;

    @NotBlank(message = "destinationAddress è obbligatorio e non può essere vuoto")
    private String destinationAddress;

    @NotNull(message = "scheduledDate è obbligatorio")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @FutureOrPresent(message = "La data prevista non può essere nel passato")
    private LocalDate scheduledDate;

    private String notes;

    @NotNull(message = "products è obbligatorio")
    @NotEmpty(message = "Almeno un prodotto con quantità è obbligatorio")
    private Map<Long, Integer> products;
}
