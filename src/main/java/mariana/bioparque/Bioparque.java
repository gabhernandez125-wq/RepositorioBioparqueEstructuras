/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mariana.bioparque;

import java.util.Scanner;

/**
 *
 * @author 70GA
 */
public class Bioparque {
    public static void main(String[] args) {
            Inventario gestionar = new Inventario ();
            Scanner lector = new Scanner (System.in);

        boolean activo=true;
    int opc;
        // contruir el menu 
        do{
            System.out.println("==== Bievenido a Bioparque ====");
            System.out.println("==== Seleccione una opción====");
            System.out.println("1. Registar animal");
            System.out.println("2. Listar todos los animales");
            System.out.println("3. Ruscar animal por codgio");
            System.out.println("4. Actualizar datos de un animal");
            System.out.println("5. Retirar animal");
            System.out.println("6. Fltrar por categoria o estado");
            System.out.println("7. Ejecutar comportamientos");
            System.out.println("8. Ver resumen del inventario");
            System.out.println("0. Salir");
            System.out.println("===============================");
            System.out.print("Selecciona una opcion");
            opc = Integer.parseInt(lector.nextLine());
            // contruir en el computador
            switch (opc) {
            case 1 -> gestionar.Agregar_animales();
            case 2 -> gestionar.Listar_animales();
            case 3 -> gestionar.buscar_animal();
            case 4 -> gestionar.actualizar_datos();
            case 5 -> gestionar.retirar_animal();
            case 6 -> gestionar.filtrar_CYE();
            case 7 -> gestionar.ejecutar_comportamiento();
            case 8 -> gestionar.resumen_inventario();
            case 0 -> {
                activo = false;
                System.out.println("usted ha salido del sistema ");
                    }
                default -> System.out.println("Ha ingresado mal la opcion");
        }
            
        }while (activo);
    }

}
