package gerenciamentocomputadores;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class computador {
    private PlacaMae placamae;
    private Processador processador;
    private List<Periferico> listaperiferico = new ArrayList();
    Scanner tt = new Scanner(System.in);
    
    public computador(PlacaMae placamae, Processador processador, Periferico perifericoInicial) {
        this.placamae = placamae;
        this.processador = processador;
        this.listaperiferico.add(perifericoInicial);
    }

    public computador(PlacaMae placamae, Processador processador) {
        this.placamae = placamae;
        this.processador = processador;
    }

    public computador() {
    }
    
    public void exibirRelatorio(){
        System.out.println("--- RELATORIO ---");
        
        System.out.println("-- Placa Mãe --");
        System.out.println("- Marca: ");
        System.out.println(this.placamae.getMarca());
        System.out.println("- Modelo: ");
        System.out.println(this.placamae.getModelo());
        System.out.println("");
        
        System.out.println("-- Processador --");
        System.out.println("- Modelo: ");
        System.out.println(this.processador.getModelo());
        System.out.println("- Frequencia: ");
        System.out.println(this.processador.getFrequencia());
        System.out.println("");
        
        System.out.println("-- Periferico --");
        for(Periferico p : listaperiferico){
            System.out.println("- Nome: ");
            System.out.println(p.getNome());
            System.out.println("- Tipo: ");
            System.out.println(p.getTipo());
        }
        System.out.println("");
    }
    
    public void adicionarPeriferico(Periferico periferico){
        System.out.println("Insira o nome periferico a ser adicionado: ");
        String nome = tt.nextLine();
        periferico.setNome(nome);
        
        System.out.println("Insira o tipo do periferico a ser adicionado: ");
        String tipo = tt.nextLine();
        periferico.setTipo(tipo);
        
        
        this.listaperiferico.add(periferico);
        System.out.println("Periferico Adicionado");
    }

    public void desconectarPerifericos(){
        this.listaperiferico.clear();
        System.out.println("Perifericos Desconectados");
    }
}
