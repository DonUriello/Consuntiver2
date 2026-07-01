package it.donuriello.consuntiver2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto di ingresso dell'applicazione Consuntiver2.
 *
 * <p>Avvia il contesto Spring Boot con la configurazione automatica,
 * la scansione dei componenti a partire da questo package e il web server
 * embedded (Tomcat).</p>
 */
@SpringBootApplication
public class Consuntiver2Application {

    public static void main(String[] args) {
        SpringApplication.run(Consuntiver2Application.class, args);
    }

}
