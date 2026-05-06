package tp2;

import java.util.*;

public class ejercicio2 {
    
    public static void main(String[] args) {
        ejercicio1_1();
    


    }
    public static void ejercicio1_1 () {

 // tamaño 5 
        int [] [] numeros = new int [5] [5];
        //agregas valores  
    for (int i=0; i < 5; i++) {

        for (int j =0; j< 5; j++){

            numeros[i] [j] = i ; 
        }
    }

        //actualizar 
        numeros [2] [0] = 66; 

        //recuperar ultimo elemento 
        System.out.println("Ejercicio1_1");
        System.out.println(numeros.length);

    }
    public static void ejercicio1_2 (){

        String [] nombres = {"lucila","claudia","marcos","bautista","gonzalo"}; 

        //ordenar elementos 
        Arrays.sort(nombres);
        System.out.println("Ejercicio1_2");
        System.out.println(Arrays.binarySearch(nombres,"bautista"));


    }

    public static void ejercicio2_1(){

        ArrayList <String> elementos = new ArrayList<>(); 

        elementos.add("juan"); 
        elementos.add("martin");
        elementos.add("natalia"); 

        elementos.set(1,"pan"); 

        System.out.println("Ejercicio2_1");
        System.out.println(elementos.get(0));
        elementos.remove(2); 

    }

    public static void ejercicio2_2 (){

       List<String> inmutable = List.of( "A", "B","C"); 
       LinkedList <String> lista = new LinkedList<>(inmutable);

       lista.add (1,"X");

       System.out.println("Ejercicio2_2");
       System.out.println(lista);

    }
    public static void ejercicio3_1  () {

        HashSet <Integer> set = new HashSet<>(); 
        
        set.add(10);
        set.add(10); 
        set.add(10);

        System.out.println("Tamaño"+ set.size());
        System.out.println("existe 10 ?"+ set.contains(10));
        set.remove(10);
        System.out.println("Ejercicio3_1");
        System.out.println(set);
    }
    public static void ejercicio3_2 (){

       ArrayDeque <String> cola = new ArrayDeque<>(); 

       cola.addFirst("Inicio");
       cola.addLast("final");
       
       System.out.println(cola);

       cola.removeFirst(); 
       cola.removeLast(); 

       System.out.println("Ejercicio3_2");
       System.out.println(cola);
    }

    public static void ejercicio4_1 (){

        HashMap <Integer, String>  mapa = new HashMap<>(); 
         mapa.put(1, "Lucila"); 
         mapa.put(2, "Laura"); 
         mapa.put (3, "Gonzalo"); 

         System.out.println("usuario 2:"+ mapa.get (2 ));

         mapa.replace(2, "Maria"); 
         mapa.remove(1);
         
         System.out.println("Ejercicio4_1");
         System.out.println(mapa);
    }

    public static void ejercicio4_2 (){

        TreeMap <Integer,String> mapa = new TreeMap<>(); 
        mapa.put(1,"Ana");
        mapa.put(2, "Carla");
        mapa.put(3, "Bautista"); 

        System.out.println("Ejercicio4_2");
        for (Integer clave : mapa.keySet()) {
            System.out.println(clave + "->"+ mapa.get(clave));

        }

    }
    

    public static void ejercicio5_1() {
        List<Empleado> lista = new ArrayList<>();

        lista.add(new Empleado("Lucila", 25));
        lista.add(new Empleado("Ana", 30));
        lista.add(new Empleado("Carlos", 20));

        Collections.sort(lista);

        System.out.println("Ejercicio5_1");
        System.out.println(lista);
    }

    public static void ejercicio5_2() {
        List<Empleado> lista = new ArrayList<>();

        lista.add(new Empleado("Lucila", 25));
        lista.add(new Empleado("Ana", 30));
        lista.add(new Empleado("Carlos", 20));

        Collections.sort(lista, new ComparadorNombre());

        System.out.println("Ejercicio5_2");
        System.out.println(lista);
    }
}


class Empleado implements Comparable<Empleado> {
    String nombre;
    int edad;

    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public int compareTo(Empleado otro) {
        return this.edad - otro.edad;
    }

    public String toString() {
        return nombre + " - " + edad;
    }
}

class ComparadorNombre implements Comparator<Empleado> {
    public int compare(Empleado e1, Empleado e2) {
        return e1.nombre.compareTo(e2.nombre);
    }
}




    



