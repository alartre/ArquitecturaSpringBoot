package com.scalian.BaseDB;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Base2 {
    @Id
    @GeneratedValue
    private Long id;
    private String nombre;
    private String apellido;
    private Long telefono;
    private String mensaje;


}
