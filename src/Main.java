import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de estudiantes: ");
        int n = sc.nextInt();
        int aprob = 0;
        int reprob = 0;
        double[] notas = new double[n];
        double sum=0;
        double may=notas[0];
        double men=notas[0];
        for (int i = 0; i < n; i++) {
            do {
                System.out.print("Ingrese la nota del estudiante " + (i + 1) + " De 0 a 5: ");
                notas[i] = sc.nextDouble();
                if (notas[i] < 0 || notas[i] > 5) {
                    System.out.println("Error debe tener un rango de 0 a 5");
                }

            } while (notas[i] < 0 || notas[i] > 5);
        }
        System.out.println("Notas ingresadas:");
        for (int i = 0; i < n; i++) {
            System.out.println("Estudiante N° " + (i + 1) + ": " + notas[i]);
            sum += notas[i];
            if (notas[i] > may) {
                may = notas[i];
            }if (notas[i] < men) {
                men = notas[i];
            }if (notas[i] >= 3.0) {
                aprob++;
            }else{
                reprob++;
            }
        }
        double prom=sum/n;
        System.out.println(" ");
        System.out.println("El promedio es de: " + prom);
        System.out.println("Nota mayor: " + may);
        System.out.println("Nota menor: " + men);
        System.out.println("Los estudiantes aprobados son: " + aprob);
        System.out.println("Los estudiantes reprobados son: " + reprob);
        sc.close();
    }
}