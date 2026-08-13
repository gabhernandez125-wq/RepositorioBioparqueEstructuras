/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mariana.bioparque;

/**
 *
 * @author 70GA
 */
public class Animal {
        private int codigo;
        private String nombre;
        private int categoria;
        private int edad;
        private String sexo;
        private double peso;
        private String habitat;
        private Estado_salud Estado_salud;
        private Estado_inventario Estado_inventario;
        private String fecha_ingreso;

    public Animal(int codigo, String nombre, int categoria, int edad, String sexo, double peso, String habitat, Estado_salud Estado_salud, Estado_inventario Estado_inventario, String fecha_ingreso) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.edad = edad;
        this.sexo = sexo;
        this.peso = peso;
        this.habitat = habitat;
        this.Estado_salud = Estado_salud;
        this.Estado_inventario = Estado_inventario;
        this.fecha_ingreso = fecha_ingreso;
    }

    public Animal() {
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public Estado_salud getEstado_salud() {
        return Estado_salud;
    }

    public void setEstado_salud(Estado_salud Estado_salud) {
        this.Estado_salud = Estado_salud;
    }

    public Estado_inventario getEstado_inventario() {
        return Estado_inventario;
    }

    public void setEstado_inventario(Estado_inventario Estado_inventario) {
        this.Estado_inventario = Estado_inventario;
    }

    public String getFecha_ingreso() {
        return fecha_ingreso;
    }

    public void setFecha_ingreso(String fecha_ingreso) {
        this.fecha_ingreso = fecha_ingreso;
    }

   

 
}
