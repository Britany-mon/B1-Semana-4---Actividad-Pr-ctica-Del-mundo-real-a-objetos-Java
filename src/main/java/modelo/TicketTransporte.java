package src.main.java.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

public class TicketTransporte {
    private String tipoTransporte;
    private String origen;
    private String destino;
    private LocalDate fechaViaje;
    private LocalTime horaViaje;
    private int asiento;
    private String tipoAsiento;
    private double precio;

    // Constructor por defecto
    public TicketTransporte() {
        this.tipoTransporte = "";
        this.origen = "";
        this.destino = "";
        this.fechaViaje = LocalDate.now();
        this.horaViaje = LocalTime.now();
        this.asiento = 1;
        this.tipoAsiento = "Económico";
        this.precio = 0.0;
    }

    // Constructor con parámetros
    public TicketTransporte(String tipoTransporte, String origen, String destino, 
                          LocalDate fechaViaje, LocalTime horaViaje, 
                          int asiento, String tipoAsiento, double precio) {
        // Validaciones
        if (tipoTransporte == null || tipoTransporte.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de transporte no puede estar vacío");
        }
        if (origen == null || origen.trim().isEmpty()) {
            throw new IllegalArgumentException("El origen no puede estar vacío");
        }
        if (destino == null || destino.trim().isEmpty()) {
            throw new IllegalArgumentException("El destino no puede estar vacío");
        }
        if (fechaViaje == null) {
            throw new IllegalArgumentException("La fecha del viaje no puede ser nula");
        }
        if (fechaViaje.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha del viaje no puede ser anterior a hoy");
        }
        if (horaViaje == null) {
            throw new IllegalArgumentException("La hora del viaje no puede ser nula");
        }
        if (asiento <= 0) {
            throw new IllegalArgumentException("El número de asiento debe ser positivo");
        }
        if (tipoAsiento == null || tipoAsiento.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de asiento no puede estar vacío");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        // Asignaciones
        this.tipoTransporte = tipoTransporte.trim();
        this.origen = origen.trim();
        this.destino = destino.trim();
        this.fechaViaje = fechaViaje;
        this.horaViaje = horaViaje;
        this.asiento = asiento;
        this.tipoAsiento = tipoAsiento.trim();
        this.precio = precio;
    }

    public String getTipoTransporte() {
        return tipoTransporte;
    }

    public void setTipoTransporte(String tipoTransporte) {
        if (tipoTransporte == null || tipoTransporte.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de transporte no puede estar vacío");
        }
        this.tipoTransporte = tipoTransporte.trim();
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        if (origen == null || origen.trim().isEmpty()) {
            throw new IllegalArgumentException("El origen no puede estar vacío");
        }
        this.origen = origen.trim();
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        if (destino == null || destino.trim().isEmpty()) {
            throw new IllegalArgumentException("El destino no puede estar vacío");
        }
        this.destino = destino.trim();
    }

    public LocalDate getFechaViaje() {
        return fechaViaje;
    }

    public void setFechaViaje(LocalDate fechaViaje) {
        if (fechaViaje == null) {
            throw new IllegalArgumentException("La fecha del viaje no puede ser nula");
        }
        if (fechaViaje.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha del viaje no puede ser anterior a hoy");
        }
        this.fechaViaje = fechaViaje;
    }

    public LocalTime getHoraViaje() {
        return horaViaje;
    }

    public void setHoraViaje(LocalTime horaViaje) {
        if (horaViaje == null) {
            throw new IllegalArgumentException("La hora del viaje no puede ser nula");
        }
        this.horaViaje = horaViaje;
    }

    public int getAsiento() {
        return asiento;
    }

    public void setAsiento(int asiento) {
        if (asiento <= 0) {
            throw new IllegalArgumentException("El número de asiento debe ser positivo");
        }
        this.asiento = asiento;
    }

    public String getTipoAsiento() {
        return tipoAsiento;
    }

    public void setTipoAsiento(String tipoAsiento) {
        if (tipoAsiento == null || tipoAsiento.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de asiento no puede estar vacío");
        }
        this.tipoAsiento = tipoAsiento.trim();
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "TicketTransporte{" +
                "tipoTransporte='" + tipoTransporte + '\'' +
                ", origen='" + origen + '\'' +
                ", destino='" + destino + '\'' +
                ", fechaViaje=" + fechaViaje +
                ", horaViaje=" + horaViaje +
                ", asiento=" + asiento +
                ", tipoAsiento='" + tipoAsiento + '\'' +
                ", precio=" + precio +
                '}';
    }
}