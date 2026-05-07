import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa Calificacion 1:");
        int calificacion1 = sc.nextInt();
        System.out.println("Ingresa Calificacion 2:");
        int calificacion2 = sc.nextInt();
        System.out.println("Ingresa Calificacion 3:");
        int calificacion3 = sc.nextInt();

        int promedio = (calificacion1 + calificacion2 + calificacion3) / 3;

        if (promedio>7 && promedio<10){
            System.out.println("Aprobaste");
        }else if (promedio<7){
            System.out.println("No Aprobaste");
        } else if (promedio == 10) {
            System.out.println("Es calificacion de excelencia");
        }

    }
}