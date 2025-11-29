package com.scalian.controller;

import com.scalian.service.Productor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/kafka")
public class ControladorKafka {

    private final Productor productor;

    public ControladorKafka(Productor productor) {
        this.productor = productor;
    }

    @PostMapping(value = "/publish")
    public void sendMessageToKafkaTopic(@RequestParam("message") String message) {
        this.productor.sendMessage(message);
    }

    @GetMapping("/test")
    public String testKafka(@RequestParam String message) {
        productor.sendMessage(message);
        return "Mensaje enviado: " + message;
    }

}
