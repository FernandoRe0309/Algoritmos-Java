import java.util.Scanner;
import opciones.*;
public class main {
    public static void main (String[] args){

        Scanner S1 = new Scanner(System.in);
        

        System.out.println("--Algoritmos--");

        while(true){         
            System.out.println("-------------- Menu --------------");
            System.out.println("1. Selection sort (selección)");
            System.out.println("2. Bubble sort (burbuja)");
            System.out.println("3. Insertion sort (inserción)");
            System.out.println("4. Merge sort (combinación)");
            System.out.println("5. Quick sort (rápida)");
            System.out.println("6. Heap sort (montón)");
            System.out.println("7. Counting sort (conteo)");
            System.out.println("8. Radix sort (raíz)");
            System.out.println("9. Bucket sort (cubo)");

            System.out.println("Elige la opcion del algoritmo que quieres usar (1-9 y 0 para salir): ");
            int opcionMenu = S1.nextInt();
            if(opcionMenu == 1){
                System.out.println("Elegiste Selection Sort");
                SelectionSort SS1 = new SelectionSort();
                SS1.selectionSort();
            }
            if(opcionMenu == 2){
                System.out.println("Elegiste Bubble Sort");
            }
            if(opcionMenu == 3){
                System.out.println("Elegiste Insertion Sort");
            }
            if(opcionMenu == 4){
                System.out.println("Elegiste Merge Sort");
            }
            if(opcionMenu == 5){
                System.out.println("Elegiste Quick Sort");
            }
            if(opcionMenu == 6){
                System.out.println("Elegiste Heap Sort");
            }
            if(opcionMenu == 7){
                System.out.println("Elegiste Counting Sort");
            }
            if(opcionMenu == 8){
                System.out.println("Elegiste Radix Sort");
            }
            if(opcionMenu == 9){
                System.out.println("Elegiste Bucket Sort");
            }
        }
    }
}