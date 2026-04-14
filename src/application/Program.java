package application;

import model.entities.BrazilInterestService;
import model.entities.InterestService;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);

        System.out.print("Quantidade: ");
        double amount = input.nextDouble();
        System.out.print("Meses: ");
        int months = input.nextInt();

        InterestService service = new BrazilInterestService(2.0);

        System.out.printf("Pagamento após %d meses:%n", months);
        System.out.printf("%.2f%n", service.payment(amount, months));
    }
}
