/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mariana.bioparque;

/**
 *
 * @author 70GA
 */
public class Ave extends Animal {
    double envergadura;
    boolean puede_volar;

    public Ave(double envergadura, boolean puede_volar, int codigo, String nombre, int categoria, int edad, String sexo, double peso, String habitat, mariana.bioparque.Estado_salud Estado_salud, mariana.bioparque.Estado_inventario Estado_inventario, String fecha_ingreso) {
        super(codigo, nombre, categoria, edad, sexo, peso, habitat, Estado_salud, Estado_inventario, fecha_ingreso);
        this.envergadura = envergadura;
        this.puede_volar = puede_volar;
    }


    public Ave() {
    }

    public double getEnvergadura() {
        return envergadura;
    }

    public void setEnvergadura(double envergadura) {
        this.envergadura = envergadura;
    }

    public boolean isPuede_volar() {
        return puede_volar;
    }

    public void setPuede_volar(boolean puede_volar) {
        this.puede_volar = puede_volar;
    }
    
  
 
}
