package com.peter.herovault.entity;

import jakarta.persistence.*;

@Entity // Define la clase como una entidad JPA
@Table(name = "heroes") // Especifica el nombre de la tabla en la base de datos
public class Heroe {

    @Id // Indica que este campo es la clave primaria de la entidad
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configura la generación automática del ID
    private Long id;

    @Column(nullable = false, unique = true) // Especifica que el campo no puede ser nulo y debe ser único
    private String alias;

    @Column(nullable = false)
    private String nombreReal;

    @Column(nullable = false)
    private String poder;

    private Integer nivel;

    private Boolean enMision = false;

    public Heroe() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getNombreReal() {
        return nombreReal;
    }

    public void setNombreReal(String nombreReal) {
        this.nombreReal = nombreReal;
    }

    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }

    public Boolean getEnMision() {
        return enMision;
    }

    public void setEnMision(Boolean enMision) {
        this.enMision = enMision;
    }
}