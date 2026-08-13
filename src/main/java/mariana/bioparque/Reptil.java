/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mariana.bioparque;

/**
 *
 * @author 70GA
 */
public class Reptil extends Animal{
    String tipo_escamas;

    public Reptil(String tipo_escamas, int codigo, String nombre, int categoria, int edad, String sexo, double peso, String habitat, mariana.bioparque.Estado_salud Estado_salud, mariana.bioparque.Estado_inventario Estado_inventario, String fecha_ingreso) {
        super(codigo, nombre, categoria, edad, sexo, peso, habitat, Estado_salud, Estado_inventario, fecha_ingreso);
        this.tipo_escamas = tipo_escamas;
    }

    public Reptil() {
    }
    
    public String getTipo_escamas() {
        return tipo_escamas;
    }

    public void setTipo_escamas(String tipo_escamas) {
        this.tipo_escamas = tipo_escamas;
    }
    
}
