import java.time.*;
import java.util.*;


public class ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Día: ");
        int dia = sc.nextInt();
        System.out.print("Mes: ");
        int mes = sc.nextInt();
        System.out.print("Año: ");
        int anio = sc.nextInt();
        LocalDate nac = LocalDate.of(anio, mes, dia);
        LocalDate hoy = LocalDate.now();
        Period periodo = Period.between(nac, hoy);
        System.out.println("Edad: " + periodo.getYears() + " años, " + periodo.getMonths() + " meses, " + periodo.getDays() + " días");
    }
}