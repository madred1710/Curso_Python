
package renta_vehiculo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "empleado")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_empleado", nullable = false,
            unique = true, length = 20)
    private String idEmpleado;

    @Column(name = "full_name", nullable = false,
            length = 100)
    private String fullName;

    @Column(name = "cumpleanos", nullable = false)
    private LocalDate cumpleanos;

    @Column(name = "telefono", nullable = false,
            length = 20)
    private String telefono;

    @Column(name = "username", nullable = false,
            unique = true, length = 50)
    private String username;

    @Column(name = "password_empleado", nullable = false,
            length = 255)
    private String passwordEmpleado;

    // Constructor 
    public Empleado() {
    }

    // Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getCumpleanos() {
        return cumpleanos;
    }

    public void setCumpleanos(LocalDate cumpleanos) {
        this.cumpleanos = cumpleanos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordEmpleado() {
        return passwordEmpleado;
    }

    public void setPasswordEmpleado(String passwordEmpleado) {
        this.passwordEmpleado = passwordEmpleado;
    }
}
