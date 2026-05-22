import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double valordosaque;

        System.out.print("Digite a quantidade de notas de 10:");
        int notasdez = sc.nextInt();

        Conta conta = new Conta(200);
        Caixa caixa = new Caixa(notasdez);

        System.out.print("Digite o valor do saque:");
        valordosaque = sc.nextDouble();

        try {

            if (valordosaque > conta.getSaldo()) {
                throw new semsaldoException();
            }

            conta.sacar(valordosaque);

            int notas = (int) valordosaque / 10;

            if (notas > caixa.getNotasdez()) {
                throw new semcedulasException();
            }

            caixa.retirarNotas(notas);

            System.out.println("Saque realizado com sucesso");
            System.out.println("Valor sacado: " + valordosaque);

        } catch (semsaldoException e) {

            System.out.println(e.getMessage());

        } catch (semcedulasException e) {

            conta.devolver(valordosaque);

            System.out.println(e.getMessage());
            System.out.println("O saldo foi devolvido para a conta");
        }

        System.out.println("Saldo atual " + conta.getSaldo());

        sc.close();
    }
}