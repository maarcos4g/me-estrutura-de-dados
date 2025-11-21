import tads.*;
import dominio.*;
import java.util.Scanner;

public class App {
    private static ListaDuplamenteEncadeada<Emergencia> dbEmergencias = new ListaDuplamenteEncadeada<>();
    private static ListaDuplamenteEncadeada<TelefoneUtil> dbTelefones = new ListaDuplamenteEncadeada<>();
    private static ListaDuplamenteEncadeada<ItemKit> dbKits = new ListaDuplamenteEncadeada<>();
    private static ListaDuplamenteEncadeada<TermoGlossario> dbGlossario = new ListaDuplamenteEncadeada<>();
    private static ListaDuplamenteEncadeada<ContraIndicacao> dbMitos = new ListaDuplamenteEncadeada<>();
    private static ListaDuplamenteEncadeada<HospitalRef> dbHospitais = new ListaDuplamenteEncadeada<>();

    private static Pilha<Historico> historicoPilha = new Pilha<>();
    private static Fila<String> dicasFila = new Fila<>();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarSistema();

        boolean executando = true;

        while (executando) {
            limparTela();
            exibirCabecalho();
            exibirMenuPrincipal();
            
            System.out.print(">> Escolha uma opção: ");
            String opcao = scanner.nextLine();
            
            switch (opcao) {
                case "1": listarCategorias(); break;
                case "2": buscarPorSintoma(); break;
                case "3": indiceAZ(); break;
                case "4": listarTelefones(); break;
                case "5": listarHospitais(); break;
                case "6": listarItensKit(); break;
                case "7": listarGlossario(); break;
                case "8": listarMitos(); break;
                case "9": verHistorico(); break;
                case "10": 
                case "0":
                    System.out.println("Encerrando o sistema... Fique seguro!");
                    executando = false; 
                    break;
                default: 
                    System.out.println("Opção inválida! Pressione ENTER.");
                    scanner.nextLine();
            }
            
            if (executando) {
                System.out.println("\n[Pressione ENTER para continuar]");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void listarCategorias() {
        System.out.println("\n=== 1. CATEGORIAS ===");
        System.out.println("1. Traumas Físicos (Cortes, Fraturas)");
        System.out.println("2. Clínicos (Infarto, AVC, Desmaio)");
        System.out.println("3. Ambientais (Queimadura, Afogamento)");
    }

    private static void buscarPorSintoma() {
        System.out.println("\n=== 2. BUSCA POR SINTOMA ===");
        System.out.print("Digite o que sente (ex: queimou, arde): ");
        String busca = scanner.nextLine().toLowerCase();
        
        boolean encontrou = false;
        for(int i=0; i < dbEmergencias.getTamanho(); i++) {
            Emergencia e = dbEmergencias.get(i);
            if(e.descricao.toLowerCase().contains(busca) || e.titulo.toLowerCase().contains(busca)) {
                exibirDetalhesEmergencia(e);
                encontrou = true;
            }
        }
        if(!encontrou) System.out.println("Nenhuma emergência encontrada.");
    }

    private static void indiceAZ() {
        System.out.println("\n=== 3. ÍNDICE A-Z ===");
        for(int i=0; i < dbEmergencias.getTamanho(); i++) {
            System.out.println("[" + (i+1) + "] " + dbEmergencias.get(i).titulo);
        }
        System.out.print("Digite o número para abrir: ");
        try {
            int escolha = Integer.parseInt(scanner.nextLine());
            if(escolha > 0 && escolha <= dbEmergencias.getTamanho()) {
                exibirDetalhesEmergencia(dbEmergencias.get(escolha - 1));
            }
        } catch (Exception e) { System.out.println("Entrada inválida."); }
    }

    private static void exibirDetalhesEmergencia(Emergencia e) {
        limparTela();
        System.out.println("========================================");
        System.out.println(" EMERGÊNCIA: " + e.titulo.toUpperCase());
        System.out.println(" GRAVIDADE: " + e.gravidade);
        System.out.println(" TEMPO RESPOSTA: " + e.tempoResposta);
        System.out.println("========================================");
        System.out.println("O QUE FAZER:\n" + e.passoAPasso);
        
        if(e.requer192) {
            System.out.println("\n########################################");
            System.out.println(" ATENÇÃO: LIGUE 192 IMEDIATAMENTE!");
            System.out.println("########################################");
        }
        
        historicoPilha.empilhar(new Historico(e.titulo));
    }

    private static void listarTelefones() {
        System.out.println("\n=== 4. TELEFONES ÚTEIS ===");
        for(int i=0; i < dbTelefones.getTamanho(); i++) {
            System.out.println(dbTelefones.get(i).toString());
        }
    }

    private static void listarHospitais() {
        System.out.println("\n=== 5. HOSPITAIS DE REFERÊNCIA ===");
        for(int i=0; i < dbHospitais.getTamanho(); i++) {
            System.out.println("- " + dbHospitais.get(i).toString());
        }
    }

    private static void listarItensKit() {
        System.out.println("\n=== 6. ITENS DE KIT SUGERIDOS ===");
        for(int i=0; i < dbKits.getTamanho(); i++) {
            System.out.println("- " + dbKits.get(i).toString());
        }
    }

    private static void listarGlossario() {
        System.out.println("\n=== 7. GLOSSÁRIO MÉDICO ===");
        for(int i=0; i < dbGlossario.getTamanho(); i++) {
            System.out.println(dbGlossario.get(i).toString());
        }
    }

    private static void listarMitos() {
        System.out.println("\n=== 8. MITOS E CONTRAINDICAÇÕES ===");
        for(int i=0; i < dbMitos.getTamanho(); i++) {
            ContraIndicacao c = dbMitos.get(i);
            System.out.println(c.toString());
            System.out.println("   Por que não? " + c.explicacaoCientifica);
        }
    }

    private static void verHistorico() {
        System.out.println("\n=== 9. HISTÓRICO DE VISUALIZAÇÃO (Pilha LIFO) ===");
        if(historicoPilha.estaVazia()) {
            System.out.println("(Vazio)");
        } else {
            System.out.println("Última leitura feita: " + historicoPilha.topo().toString());
        }
    }

    private static void exibirCabecalho() {
        System.out.println("======================================");
        System.out.println("   GUIA RÁPIDO DE EMERGÊNCIAS (v2.0)");
        System.out.println("======================================");
        
        if(!dicasFila.estaVazia()) {
            String dica = dicasFila.desenfileirar();
            System.out.println(" [DICA]: " + dica);
            dicasFila.enfileirar(dica);
        }
        System.out.println("--------------------------------------");
    }

    private static void exibirMenuPrincipal() {
        System.out.println("1. Emergências por Categoria");
        System.out.println("2. Buscar por Sintoma");
        System.out.println("3. Índice A-Z");
        System.out.println("4. Telefones Úteis");
        System.out.println("5. Hospitais de Referência");
        System.out.println("6. Itens de Kit Sugeridos");
        System.out.println("7. Glossário de Termos");
        System.out.println("8. Mitos e Contraindicações");
        System.out.println("9. Histórico de Visualização");
        System.out.println("10. Sair");
    }
    
    private static void limparTela() {
        for(int i=0; i<50; i++) System.out.println();
    }

    private static void inicializarSistema() {
        
        dbEmergencias.adicionarNoFim(new Emergencia(1, "Queimadura Térmica", "Lesão por calor", "Média", 
            "1. Água corrente por 10min.\n2. Não use gelo.\n3. Cubra com pano limpo.", "Imediato", false, "Cruz Vermelha"));
            
        dbEmergencias.adicionarNoFim(new Emergencia(2, "Engasgo", "Via aérea bloqueada", "Alta", 
            "1. Tossir.\n2. Heimlich.", "Segundos", true, "Bombeiros"));
        
        dbTelefones.adicionarNoFim(new TelefoneUtil("SAMU", "192", "Urgência"));
        dbTelefones.adicionarNoFim(new TelefoneUtil("Bombeiros", "193", "Resgate"));
        
        dbKits.adicionarNoFim(new ItemKit("Gaze Estéril", "Cobrir feridas"));
        dbKits.adicionarNoFim(new ItemKit("Soro Fisiológico", "Limpeza"));
        
        dbHospitais.adicionarNoFim(new HospitalRef("HUSE", "Av. Tancredo Neves"));
        
        dbGlossario.adicionarNoFim(new TermoGlossario("RCP", "Reanimação Cardiopulmonar."));
        
        dbMitos.adicionarNoFim(new ContraIndicacao("Pasta de dente em queimadura", "Causa infecção."));

        dicasFila.enfileirar("Mantenha a calma.");
        dicasFila.enfileirar("Verifique a validade do kit.");
        dicasFila.enfileirar("Em dúvida, ligue 192.");
    }
}