import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String nomeDoCliente = "Gustavo Neres dos Santos";
        String tipoDeConta = "corrente";
        double saldoInicial = 0;


        System.out.println("Nome do cliente: " + nomeDoCliente);
        System.out.println("Tipo de conta: " + tipoDeConta);
        System.out.println("Saldo em conta: " + saldoInicial);

        while (true){

            System.out.println("MENU DE OPÇÕES:");
            System.out.println("1. Depositar");
            System.out.println("2. Sacar");
            System.out.println("3. Ver saldo");
            System.out.println("4. Sair");

            int escolha = leitor.nextInt();

            if (escolha == 1){
                System.out.println("Digite o valor a ser depositado: ");
                double depositar = leitor.nextDouble();

                if (depositar <= 0){
                    System.out.println("Valor digitado é inválido.");

                }

                else {
                    saldoInicial += depositar;
                    System.out.println("Deposito realizado com sucesso, o novo saldo é: "+saldoInicial);

                }


            }


            else if (escolha == 2){
                System.out.println("Digite o valor a ser sacado: ");
                double sacar = leitor.nextDouble();

                if (sacar <= 0){
                    System.out.println("Valor digitado é inválido. ");

                }

                else if (sacar > saldoInicial){

                    System.out.println("Saldo insuficiente, seu saldo atual é: " + saldoInicial);
                }
                else {
                    saldoInicial -= sacar;
                    System.out.println("Saldo atualizado com sucesso! Seu novo saldo é: " + saldoInicial);
                }
            }





            else if (escolha == 3){
                System.out.println("seu saldo é: " + saldoInicial);


            }


            else if (escolha == 4){
                System.out.println("Finalizando aplicação.");
                break;
            }
            else{
                System.out.println("opção inválida");

            }








        }
    }
}
