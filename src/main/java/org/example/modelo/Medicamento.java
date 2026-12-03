package org.example.modelo;

import java.time.LocalDate;

/**
 * Representa un medicamento del botiquín (tabla "medicamento").
 */
public class Medicamento {

    /** Formas farmacéuticas permitidas (coinciden con el CHECK de init.sql). */
    public static final String[] FORMAS = {
            "Tableta", "Cápsula", "Jarabe", "Crema", "Gotas", "Inyectable"
    };

    private int id;
    private String nombre;
    private String principioActivo;
    private String uso;
    private String forma;
    private LocalDate vencimiento;

    public Medicamento() {
    }

    /** Constructor sin id: útil para insertar (el id lo genera la base). */
    public Medicamento(String nombre, String principioActivo, String uso,
                       String forma, LocalDate vencimiento) {
        this(0, nombre, principioActivo, uso, forma, vencimiento);
    }

    public Medicamento(int id, String nombre, String principioActivo, String uso,
                       String forma, LocalDate vencimiento) {
        this.id = id;
        this.nombre = nombre;
        this.principioActivo = principioActivo;
        this.uso = uso;
        this.forma = forma;
        this.vencimiento = vencimiento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrincipioActivo() {
        return principioActivo;
    }

    public void setPrincipioActivo(String principioActivo) {
        this.principioActivo = principioActivo;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    public String getForma() {
        return forma;
    }

    public void setForma(String forma) {
        this.forma = forma;
    }

    public LocalDate getVencimiento() {
        return vencimiento;
    }

    public void setVencimiento(LocalDate vencimiento) {
        this.vencimiento = vencimiento;
    }

    @Override
    public String toString() {
        return "Medicamento{id=" + id + ", nombre='" + nombre + "', principioActivo='" + principioActivo
                + "', uso='" + uso + "', forma='" + forma + "', vencimiento=" + vencimiento + '}';
    }
}
