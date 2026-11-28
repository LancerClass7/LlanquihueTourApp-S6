/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

/**
 *
 * @author Mapache
 */
public class GestorServicios {
    public void mostrarServiciosPrueba() {

        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.println("              LLANQUIHUE TOUR - CATALOGO DE SERVICIOS TURISTICOS (SEMANA 6)              ");
        System.out.println("-----------------------------------------------------------------------------------------\n");

        // 1. Instancias de RutaGastronomica (al menos 2)

        RutaGastronomica ruta1 = new RutaGastronomica("Sabores de Frutillar y Kuchen Tradicional", 5.7, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta del Salmon y Curanto en Angelmo", 6.2, 4);

        // 2. Instancias de PaseoLacustre (al menos 2)

        PaseoLacustre paseo1 = new PaseoLacustre("Navegacion Lago Todos los Santos", 5.2, "Catamaran");
        PaseoLacustre paseo2 = new PaseoLacustre("Travesia Bahia de Puerto Varas", 2.3, "Lancha Techada");

        // 3. Instancias de ExcursionCultural (al menos 2)

        ExcursionCultural excursion1 = new ExcursionCultural("Circuito Colonizacion Alemana", 5.0, "Museo Colonial Aleman");
        ExcursionCultural excursion2 = new ExcursionCultural("Patrimonio Jesuita e Iglesias Chiloe Continental", 7.0, "Monumento Monte Verde");

        // Despliegue por consola utilizando el método toString()

        System.out.println("--- RUTAS GASTRONOMICAS ---");
        System.out.println(ruta1);
        System.out.println(ruta2);

        System.out.println("\n--- PASEOS LACUSTRES ---");
        System.out.println(paseo1);
        System.out.println(paseo2);

        System.out.println("\n--- EXCURSIONES CULTURALES ---");
        System.out.println(excursion1);
        System.out.println(excursion2);

        System.out.println("\n------------------------------------------------------------------------------------------");

    }


}
