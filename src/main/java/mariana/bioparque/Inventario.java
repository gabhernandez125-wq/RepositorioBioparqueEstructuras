package mariana.bioparque;

import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 70GA
 */
public class Inventario {
    Scanner lector= new Scanner(System.in);
    ArrayList<Animal> misAnimales = new ArrayList <>();
    
    
    public void Agregar_animales() {

        System.out.println("Ingresar el codigo ");
        int codigo = lector.nextInt();

        for (Animal c : misAnimales) {

            if (c.getCodigo() == codigo) {
                System.out.println("este codigo ya existe");
                return;
            }
        }

        lector.nextLine();

        System.out.println("Ingresar el nombre del animal ");
        String nombre = lector.nextLine();

        System.out.println("Ingrese la categoria:");
        System.out.println("1. AVE");
        System.out.println("2. MAMIFERO");
        System.out.println("3. REPTIL");

        int categoria = Integer.parseInt(lector.nextLine());

        if (categoria < 1 || categoria > 3) {
            System.out.println("Categoria no valida");
            return;
        }

        System.out.println("Ingresar la edad del animal en meses ");
        int edad = lector.nextInt();

        if (edad < 0) {
            System.out.println("la edad no puede ser menor que cero");
            return;
        }

        System.out.println("Ingresar el peso del animal en kg");
        double peso = lector.nextDouble();

        if (peso < 0) {
            System.out.println("el peso no puede ser menor que cero");
            return;
        }

        lector.nextLine();

        System.out.println("Ingresar el sexo del animal ");
        String sexo = lector.nextLine();

        System.out.println("Ingrese el habitat ");
        String habitat = lector.nextLine();

        System.out.println("Fecha de ingreso ");
        String fecha_ingreso = lector.nextLine();

        // ESTADO DE SALUD
        System.out.println("Ingrese el estado de salud:");
        System.out.println("ENFERMO");
        System.out.println("TRATAMIENTO");
        System.out.println("MUERTO");

        String estadoSaludEnum = lector.nextLine().trim().toUpperCase();

        Estado_salud estado_salud =
                Estado_salud.valueOf(estadoSaludEnum);
        System.out.println("Ingrese el estado del inventario:");
        System.out.println("ACTIVO");
        System.out.println("OBSERBACION");
        System.out.println("RETIRADO");

        String estadoInventarioEnum =
                lector.nextLine().trim().toUpperCase();

        Estado_inventario estadoInventario =
                Estado_inventario.valueOf(estadoInventarioEnum);

        if (categoria == 1) {

            System.out.println("Ingrese la envergadura en cm:");
            double envergadura = Double.parseDouble(lector.nextLine());

            System.out.println("Puede volar si o no?");
            boolean puedeVolar =
                    Boolean.parseBoolean(lector.nextLine());
            misAnimales.add(new Ave(
                envergadura,
                puedeVolar,
                codigo,
                nombre,
                categoria,
                edad,
                sexo,
                peso,
                habitat,
                estado_salud,
                estadoInventario,
                fecha_ingreso
            ));

        } else if (categoria == 2) {
        System.out.println("Ingrese el tipo de pelaje:");
        String tipo_pelaje = lector.nextLine();

        misAnimales.add(new Mamifero(
                tipo_pelaje,
                codigo,
                nombre,
                categoria,
                edad,
                sexo,
                peso,
                habitat,
                estado_salud,
                estadoInventario,
                fecha_ingreso
        ));

        } else if (categoria == 3) {

        System.out.println("Ingrese el tipo de escamas:");
        String tipo_escamas = lector.nextLine();
        misAnimales.add(new Reptil(
                tipo_escamas,
                codigo,
                nombre,
                categoria,
                edad,
                sexo,
                peso,
                habitat,
                estado_salud,
                estadoInventario,
                fecha_ingreso
        ));
        }

        System.out.println("animal agregado con exito");
}
    public void Listar_animales (){
         if (misAnimales.isEmpty()){
            System.out.println("No hay animales registrados");
            return;
        }
        System.out.println("========================================");
        System.out.println("          LISTADO DE ANIMALES");
        System.out.println("========================================");

    for (Animal c : misAnimales) {

        System.out.println("Codigo: " + c.getCodigo());
        System.out.println("Nombre: " + c.getNombre());
        System.out.println("Categoria: " + c.getCategoria());
        System.out.println("Edad: " + c.getEdad());
        System.out.println("Sexo: " + c.getSexo());
        System.out.println("Peso: " + c.getPeso());
        System.out.println("Habitat: " + c.getHabitat());
        System.out.println("Estado de salud: " + c.getEstado_salud());
        System.out.println("Estado de inventario: " + c.getEstado_inventario());
        System.out.println("Fecha de ingreso: " + c.getFecha_ingreso());

        System.out.println("----------------------------------------");
    }
    
    }
    public void buscar_animal(){

    if (misAnimales.isEmpty()) {
        System.out.println("No hay animales registrados");
        return;
    }

    System.out.println("Ingrese el codigo del animal:");
    int codigo = lector.nextInt();

    for (Animal c : misAnimales) {

        if (c.getCodigo() == codigo) {

            System.out.println("       ANIMAL ENCONTRADO");
            System.out.println("================================");
            System.out.println("Codigo: " + c.getCodigo());
            System.out.println("Nombre: " + c.getNombre());
            System.out.println("Categoria: " + c.getCategoria());
            System.out.println("Edad: " + c.getEdad());
            System.out.println("Sexo: " + c.getSexo());
            System.out.println("Peso: " + c.getPeso());
            System.out.println("Habitat: " + c.getHabitat());
            System.out.println("Fecha de ingreso: " + c.getFecha_ingreso());
            System.out.println("Estado de salud: " + c.getEstado_salud());
            System.out.println("Estado de inventario: " + c.getEstado_inventario());

            return;
        }
    }

    System.out.println("No se encontro un animal con ese codigo");
    
    }
    public void actualizar_datos(){
        
    }
    public void retirar_animal(){
        
    }
    public void filtrar_CYE(){
        
    }
    public void ejecutar_comportamiento(){
        
    }
    public void resumen_inventario(){
        
    }
}
