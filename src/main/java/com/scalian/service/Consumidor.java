package com.scalian.service;

import com.scalian.BaseDB.Base2;
import com.scalian.BaseDB.Base2Repositorio;
import org.apache.kafka.clients.producer.Producer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.io.IOException;




@Service
public class Consumidor {

    private static final Logger logger = LoggerFactory.getLogger(Consumidor.class);
    private final Base2Repositorio repositorio;

    public Consumidor(Base2Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    @KafkaListener(topics = "TopicDePrueba", groupId = "group_id")
    public void consume(String message) {

        repositorio.save(new Base2(null, "Emiliano", "Rodriguez", 609223344L,message));

        logger.info("#### -> Consumed message -> {}", message);
    }
}