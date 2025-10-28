package src.main.java.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CafeEspecialidad {
    private String origen;
    private double temp;
    private int tamanio;
    private double precio;
    private int intensidad;
    private LocalDate fechaTostado;
    private boolean esOrganico;
    private List<String> notas;

    // Constructor por defecto
    public CafeEspecialidad() {
        this.origen = "";
        this.temp = 70.0;
        this.tamanio = 250;
        this.precio = 3.50;
        this.intensidad = 5;
        this.fechaTostado = LocalDate.now();
        this.esOrganico = false;
        this.notas = new ArrayList<>();
    }

    public CafeEspecialidad(String origen, double temp, int tamanio, double precio, 
                           int intensidad, LocalDate fechaTostado, boolean esOrganico, List<String> notas) {
        // Validaciones
        if (origen == null || origen.trim().isEmpty()) {
            throw new IllegalArgumentException("El origen no puede estar vacío");
        }
        if (temp < 0 || temp > 100) {
            throw new IllegalArgumentException("La temperatura debe estar entre 0 y 100 °C");
        }
        if (tamanio < 100 || tamanio > 1000) {
            throw new IllegalArgumentException("El tamaño debe estar entre 100 y 1000 gramos");
        }
        if (precio <= 0 || precio > 100) {
            throw new IllegalArgumentException("El precio debe estar entre 0 y 100");
        }
        if (intensidad < 1 || intensidad > 10) {
            throw new IllegalArgumentException("La intensidad debe estar entre 1 y 10");
        }
        if (fechaTostado == null) {
            throw new IllegalArgumentException("La fecha de tostado no puede ser nula");
        }
        if (fechaTostado.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de tostado no puede ser futura");
        }
        if (fechaTostado.isBefore(LocalDate.of(2010, 1, 1))) {
            throw new IllegalArgumentException("La fecha de tostado no puede ser anterior a 2010");
        }

        // Asignaciones
        this.origen = origen.trim();
        this.temp = temp;
        this.tamanio = tamanio;
        this.precio = precio;
        this.intensidad = intensidad;
        this.fechaTostado = fechaTostado;
        this.esOrganico = esOrganico;
        this.notas = (notas != null) ? new ArrayList<>(notas) : new ArrayList<>();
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

    public double getTemp() {
        return temp;
    }

    public void setTemp(double temp) {
        if (temp < 0 || temp > 100) {
            throw new IllegalArgumentException("La temperatura debe estar entre 0 y 100 °C");
        }
        this.temp = temp;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void setTamanio(int tamanio) {
        if (tamanio < 100 || tamanio > 1000) {
            throw new IllegalArgumentException("El tamaño debe estar entre 100 y 1000 gramos");
        }
        this.tamanio = tamanio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0 || precio > 100) {
            throw new IllegalArgumentException("El precio debe estar entre 0 y 100");
        }
        this.precio = precio;
    }

    public int getIntensidad() {
        return intensidad;
    }

    public void setIntensidad(int intensidad) {
        if (intensidad < 1 || intensidad > 10) {
            throw new IllegalArgumentException("La intensidad debe estar entre 1 y 10");
        }
        this.intensidad = intensidad;
    }

    public LocalDate getFechaTostado() {
        return fechaTostado;
    }

    public void setFechaTostado(LocalDate fechaTostado) {
        if (fechaTostado == null) {
            throw new IllegalArgumentException("La fecha de tostado no puede ser nula");
        }
        if (fechaTostado.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de tostado no puede ser futura");
        }
        if (fechaTostado.isBefore(LocalDate.of(2010, 1, 1))) {
            throw new IllegalArgumentException("La fecha de tostado no puede ser anterior a 2010");
        }
        this.fechaTostado = fechaTostado;
    }

    public boolean isEsOrganico() {
        return esOrganico;
    }

    public void setEsOrganico(boolean esOrganico) {
        this.esOrganico = esOrganico;
    }

    public List<String> getNotas() {
        return new ArrayList<>(notas);
    }

    public void setNotas(List<String> notas) {
        if (notas == null) {
            this.notas = new ArrayList<>();
        } else {
            this.notas = new ArrayList<>(notas);
        }
    }

    @Override
    public String toString() {
        return "CafeEspecialidad{" +
                "origen='" + origen + '\'' +
                ", temp=" + temp +
                ", tamanio=" + tamanio +
                ", precio=" + precio +
                ", intensidad=" + intensidad +
                ", fechaTostado=" + fechaTostado +
                ", esOrganico=" + esOrganico +
                ", notas=" + notas +
                '}';
    }
}