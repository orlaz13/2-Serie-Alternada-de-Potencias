import java.util.Scanner;

public class SerieAlternada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese la cantidad de términos (N): ");
        int n = sc.nextInt();
        
        int sumaTotal = 0;
        String desarrollo = "";
        
        for (int i = 1; i <= n; i++) {
            int termino = i * i;
            if (i % 2 != 0) {
                sumaTotal += termino;
                desarrollo += "+" + termino;
            } else {
                sumaTotal -= termino;
                desarrollo += "-" + termino;
            }
        }
        
        System.out.println("Desarrollo: " + desarrollo);
        System.out.println("Resultado total de la serie: " + sumaTotal);
        
        sc.close();
    }
}