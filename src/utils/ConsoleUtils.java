package utils;

import java.time.LocalDate;
import java.util.Scanner;


public class ConsoleUtils {
    private final Scanner sc = new Scanner(System.in);


    public int readInt(String label){
        System.out.print(label+": ");
        while(!sc.hasNextInt()){ System.out.print("Ingrese número válido: "); sc.next(); }
        int v = sc.nextInt(); sc.nextLine(); return v;
    }


    public double readDouble(String label){
        System.out.print(label+": ");
        while(!sc.hasNextDouble()){ System.out.print("Ingrese número válido: "); sc.next(); }
        double v = sc.nextDouble(); sc.nextLine(); return v;
    }


    public String readLine(String label){ System.out.print(label+": "); return sc.nextLine(); }


    public LocalDate readDate(String label){
        System.out.print(label+" (YYYY-MM-DD): ");
        while(true){
            String s = sc.nextLine();
            try { return LocalDate.parse(s); } catch(Exception ex){ System.out.print("Fecha inválida, intente otra vez: "); }
        }
    }
}
