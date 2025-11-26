package com.scalian.ArquitecturaSpringBoot.model.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonaDTO {
    //No queremos que muestre el campo ID.
    @Getter @Setter private String nombre;
    @Getter @Setter private int edad;

}
