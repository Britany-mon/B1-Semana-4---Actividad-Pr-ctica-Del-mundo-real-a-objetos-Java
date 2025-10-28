package src.main.java.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PerfilRedSocial {
    private String nombreUsuario;
    private String correo;
    private LocalDateTime fechaCreacion;
    private boolean esCuentaVerificada;
    private int numSeguidores;
    private List<String> intereses;
    private String biografia;
    private String urlFotoPerfil;

    // Constructor por defecto
    public PerfilRedSocial() {
        this.nombreUsuario = "";
        this.correo = "";
        this.fechaCreacion = LocalDateTime.now();
        this.esCuentaVerificada = false;
        this.numSeguidores = 0;
        this.intereses = new ArrayList<>();
        this.biografia = "";
        this.urlFotoPerfil = "";
    }

    // Constructor con parámetros
    public PerfilRedSocial(String nombreUsuario, String correo, LocalDateTime fechaCreacion,
                          boolean esCuentaVerificada, int numSeguidores, List<String> intereses,
                          String biografia, String urlFotoPerfil) {
        // Validaciones
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de usuario no puede estar vacío");
        }
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacío");
        }
        if (!correo.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("El correo no tiene un formato válido");
        }
        if (fechaCreacion == null) {
            throw new IllegalArgumentException("La fecha de creación no puede ser nula");
        }
        if (fechaCreacion.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha de creación no puede ser futura");
        }
        if (numSeguidores < 0) {
            throw new IllegalArgumentException("El número de seguidores no puede ser negativo");
        }
        if (biografia != null && biografia.length() > 500) {
            throw new IllegalArgumentException("La biografía no puede exceder los 500 caracteres");
        }
        if (urlFotoPerfil != null && !urlFotoPerfil.trim().isEmpty() && 
            !urlFotoPerfil.matches("^(http|https)://.*$")) {
            throw new IllegalArgumentException("La URL de la foto de perfil debe ser una URL válida");
        }

        // Asignaciones
        this.nombreUsuario = nombreUsuario.trim();
        this.correo = correo.trim();
        this.fechaCreacion = fechaCreacion;
        this.esCuentaVerificada = esCuentaVerificada;
        this.numSeguidores = numSeguidores;
        this.intereses = (intereses != null) ? new ArrayList<>(intereses) : new ArrayList<>();
        this.biografia = (biografia != null) ? biografia.trim() : "";
        this.urlFotoPerfil = (urlFotoPerfil != null) ? urlFotoPerfil.trim() : "";
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de usuario no puede estar vacío");
        }
        this.nombreUsuario = nombreUsuario.trim();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacío");
        }
        if (!correo.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("El correo no tiene un formato válido");
        }
        this.correo = correo.trim();
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        if (fechaCreacion == null) {
            throw new IllegalArgumentException("La fecha de creación no puede ser nula");
        }
        if (fechaCreacion.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha de creación no puede ser futura");
        }
        this.fechaCreacion = fechaCreacion;
    }

    public boolean isEsCuentaVerificada() {
        return esCuentaVerificada;
    }

    public void setEsCuentaVerificada(boolean esCuentaVerificada) {
        this.esCuentaVerificada = esCuentaVerificada;
    }

    public int getNumSeguidores() {
        return numSeguidores;
    }

    public void setNumSeguidores(int numSeguidores) {
        if (numSeguidores < 0) {
            throw new IllegalArgumentException("El número de seguidores no puede ser negativo");
        }
        this.numSeguidores = numSeguidores;
    }

    public List<String> getIntereses() {
        return new ArrayList<>(intereses);
    }

    public void setIntereses(List<String> intereses) {
        this.intereses = (intereses != null) ? new ArrayList<>(intereses) : new ArrayList<>();
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        if (biografia != null && biografia.length() > 500) {
            throw new IllegalArgumentException("La biografía no puede exceder los 500 caracteres");
        }
        this.biografia = (biografia != null) ? biografia.trim() : "";
    }

    public String getUrlFotoPerfil() {
        return urlFotoPerfil;
    }

    public void setUrlFotoPerfil(String urlFotoPerfil) {
        if (urlFotoPerfil != null && !urlFotoPerfil.trim().isEmpty() && 
            !urlFotoPerfil.matches("^(http|https)://.*$")) {
            throw new IllegalArgumentException("La URL de la foto de perfil debe ser una URL válida");
        }
        this.urlFotoPerfil = (urlFotoPerfil != null) ? urlFotoPerfil.trim() : "";
    }

    @Override
    public String toString() {
        return "PerfilRedSocial{" +
                "nombreUsuario='" + nombreUsuario + '\'' +
                ", correo='" + correo + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", esCuentaVerificada=" + esCuentaVerificada +
                ", numSeguidores=" + numSeguidores +
                ", intereses=" + intereses +
                ", biografia='" + biografia + '\'' +
                ", urlFotoPerfil='" + urlFotoPerfil + '\'' +
                '}';
    }
}