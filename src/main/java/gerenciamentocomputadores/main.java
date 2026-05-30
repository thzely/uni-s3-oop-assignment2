package gerenciamentocomputadores;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner tt = new Scanner(System.in);
        
        PlacaMae pm = new PlacaMae("modelo","marca");
        Processador pr = new Processador("modelo","freq");
        computador pc = new computador(pm,pr);
        
        while(true){
            System.out.println("\n--- BEM - VINDO ---");
            System.out.println("Selecione o que deseja fazer:");
            System.out.println("1. Adicionar Periferico");
            System.out.println("2. Desconectar Perifericos");
            System.out.println("3. Exibir Relatorio");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            int escolha = tt.nextInt();
            tt.nextLine();
            
            switch(escolha){
                case 1:
                    Periferico novoPeriferico = new Periferico();
                    pc.adicionarPeriferico(novoPeriferico);
                    break;
                    
                case 2:
                    pc.desconectarPerifericos();
                    break;
                    
                case 3:
                    pc.exibirRelatorio();
                    break;
                    
                case 0:
                System.out.println("Saindo do sistema...");
                tt.close();
                System.exit(0);
                break;
                    
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                }
        }
        
    }
}
