package com.banco.bankapi.controller.request;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;

public class NuevoUsuarioRequest {
    @NotNull(message = "El nombre debe de ser obligatorio")
    @Size(min = 3, message = "El nombre debe de tener minimo 3 caracteres")
    private String nombre;
    @NotNull(message = "la edad es obligatoria")
    @Min(value = 18, message = "Debes ser mayor de edad")
    private Integer edad;
    @NotNull(message = "La contraseña es obligatoria")
//    @Size(min = 6, message = "La contraseña debe de tener al menos 6 caracteres")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{6,}$",
            message = "La contraseña debe tener al menos 6 caracteres, una mayúscula, un número y un símbolo"
    )
    private String password;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
