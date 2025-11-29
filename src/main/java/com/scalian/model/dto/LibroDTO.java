package com.scalian.model.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LibroDTO {

    //No queremos que muestre el campo ID.
    private String titulo;
    private String autor;
    @Column(nullable = false)
    private int paginas;



    public int getId() {
        return paginas;
    }

    public void setId(int paginas) {
        this.paginas = paginas;
    }



}
