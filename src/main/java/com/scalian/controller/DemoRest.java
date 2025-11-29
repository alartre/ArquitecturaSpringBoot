package com.scalian.controller;


import com.scalian.BaseDB.Base2;
import com.scalian.BaseDB.Base2Repositorio;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoRest {

    private final Base2Repositorio repositorio;

    public DemoRest(Base2Repositorio repositorio) {
        this.repositorio = repositorio;
    }


    @GetMapping("/hello")
    public Map<String, String> hello(@RequestParam("message") String message) {
        return Map.of("message", message);
    }

    @GetMapping("/GetByName")
    public String getByName(@RequestParam("message") String nombre, HttpServletRequest request) {

        String userAgent = request.getHeader("User-Agent");
        System.out.println("User-Agent: " + userAgent);

        StringBuilder sb = new StringBuilder();
        List<Base2> tabla;
        tabla = repositorio.findByNombre(nombre);

        tabla.forEach(b ->
        {
            sb.append("<li>").append(b.toString()).append("</li>");
        });

        return (sb.toString());
    };
}

