package Sistema_conta_usuario.Application;
import Sistema_conta_usuario.Entities.ContaStreaming;
import Sistema_conta_usuario.Entities.PlanoPadrao;
import Sistema_conta_usuario.Entities.PlanoPremium;

import java.util.Scanner;
public class Main {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         System.out.println(" Cadastro de Conta Streaming ");
         System.out.print("Digite seu nome: ");
         String nome = scanner.nextLine();

         System.out.print("Digite seu e-mail: ");
         String email = scanner.nextLine();

         System.out.print("Escolha o plano (1 - Padrão  2 - Premium): ");
         int opcao = scanner.nextInt();

         ContaStreaming conta = null;

         if (opcao == 1) {
             conta = new PlanoPadrao(nome, email);
         } else if (opcao == 2) {
             conta = new PlanoPremium(nome, email);
         } else {
             System.out.println("Opção inválida! Encerrando sistema.");
             scanner.close();
             return;
         }


         System.out.println("\n" + conta.toString());

         scanner.close();
     }
}


