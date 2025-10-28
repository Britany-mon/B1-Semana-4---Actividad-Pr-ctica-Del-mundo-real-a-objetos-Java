package src.main.java.modelo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Crear instancias de CafeEspecialidad
        CafeEspecialidad cafe1 = new CafeEspecialidad(
            "Colombia", 85.5, 250, 15.99, 8,
            LocalDate.of(2025, 10, 15), true,
            Arrays.asList("Chocolate", "Caramelo", "Nueces")
        );

        CafeEspecialidad cafe2 = new CafeEspecialidad(
            "Etiopía", 90.0, 500, 25.99, 9,
            LocalDate.of(2025, 10, 20), true,
            Arrays.asList("Frutal", "Floral", "Cítrico")
        );

        // Crear instancias de TicketTransporte
        TicketTransporte ticket1 = new TicketTransporte(
            "Tren", "Madrid", "Barcelona",
            LocalDate.of(2025, 11, 1), LocalTime.of(9, 30),
            15, "Primera Clase", 89.99
        );

        TicketTransporte ticket2 = new TicketTransporte(
            "Autobús", "Valencia", "Sevilla",
            LocalDate.of(2025, 11, 5), LocalTime.of(10, 0),
            23, "Estándar", 45.50
        );

        // Crear instancias de PerfilRedSocial
        PerfilRedSocial perfil1 = new PerfilRedSocial(
            "usuario123", "usuario123@email.com",
            LocalDateTime.of(2024, 1, 1, 12, 0),
            true, 1500,
            Arrays.asList("Tecnología", "Viajes", "Fotografía"),
            "Entusiasta de la tecnología y viajero",
            "https://ejemplo.com/foto1.jpg"
        );

        PerfilRedSocial perfil2 = new PerfilRedSocial(
            "viajero456", "viajero456@email.com",
            LocalDateTime.of(2023, 6, 15, 15, 30),
            false, 850,
            Arrays.asList("Viajes", "Gastronomía", "Cultura"),
            "Explorando el mundo un plato a la vez",
            "https://ejemplo.com/foto2.jpg"
        );

        // Imprimir las instancias
        System.out.println("Cafés Especiales:");
        System.out.println(cafe1);
        System.out.println(cafe2);
        System.out.println("\nTickets de Transporte:");
        System.out.println(ticket1);
        System.out.println(ticket2);
        System.out.println("\nPerfiles de Red Social:");
        System.out.println(perfil1);
        System.out.println(perfil2);
    }
}