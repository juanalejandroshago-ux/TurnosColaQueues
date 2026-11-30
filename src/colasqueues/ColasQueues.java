/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colasqueues;

/**
 *
 * @author juan alejandro santiago
 */
public class ColasQueues {

        public static void main(String[] args) {
        Cola c = new Cola();

        System.out.println("Esta vacia: " + c.estaVacia());
        System.out.println(c.toString());

        c.encolar(10);
        c.encolar(20);
        c.encolar(30);
        c.encolar(40);
        System.out.println("Cola: " + c.toString());
        System.out.println("Tamanio: " + c.getTamanio());
        System.out.println("Frente: " + c.verFrente());
        System.out.println("Buscar 30: " + c.Buscar(30));
        System.out.println("Desencolado: " + c.desencolar());
        System.out.println("Desencolado: " + c.desencolar());
        System.out.println("Cola actual: " + c.toString());
        System.out.println("Nuevo frente: " + c.verFrente());
        System.out.println("Tamanio: " + c.getTamanio());
    }
}
