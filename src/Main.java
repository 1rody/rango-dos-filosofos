import entities.Table;

import java.util.Scanner;

public class Main {
    public static void main(String[] args)  throws InterruptedException {
        System.out.println("RANGO DOS FILOSOFOS");
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira o numero de filosofos para a mesa");
        int nph = sc.nextInt();

        while (nph < 2) {
            System.out.println("Para a mesa rodar, e necessario ao menos 2 filosofos.");
            nph = sc.nextInt();
        }

        Table table = new Table(nph);
        System.out.println("Mesa criada com sucesso.");
        System.out.println("   ");
        System.out.println("   ");
        System.out.println("   ");
        System.out.println("Quantas rodadas? (cada uma leva uns 2s)");
        int rounds = sc.nextInt();

        table.runRounds(rounds);
        System.out.println("Rango finalizado com sucesso!");
        table.printScore();
    }
}
