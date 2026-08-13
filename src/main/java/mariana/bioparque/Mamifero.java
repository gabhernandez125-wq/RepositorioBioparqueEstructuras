/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mariana.bioparque;

/**
 *
 * @author 70GA
 */
public class Mamifero extends Animal {
    private String tipo_pelaje;
    
    public Mamifero(String tipo_pelaje, int codigo, String nombre, int categoria, int edad, String sexo, double peso, String habitat, mariana.bioparque.Estado_salud Estado_salud, mariana.bioparque.Estado_inventario Estado_inventario, String fecha_ingreso) {
        super(codigo, nombre, categoria, edad, sexo, peso, habitat, Estado_salud, Estado_inventario, fecha_ingreso);
        this.tipo_pelaje = tipo_pelaje;
    }


    public String getTipo_pelaje() {
        return tipo_pelaje;
    }

    public void setTipo_pelaje(String tipo_pelaje) {
        this.tipo_pelaje = tipo_pelaje;
    }


    
}
