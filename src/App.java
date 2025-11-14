import tads.Emergencia;
import tads.ListaDuplamenteEncadeada;
import java.util.Scanner;

public class App {

    private static ListaDuplamenteEncadeada<Emergencia> menuEmergencias;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        carregarEmergencias();

        loopPrincipal();

        System.out.println("Saindo... Lembre-se: em casos graves, ligue 192.");
        scanner.close();
    }

    private static void loopPrincipal() {
        while (true) {
            limparTela();
            exibirMenuPrincipal();
            String escolha = scanner.nextLine();

            if (escolha.equals("0")) {
                break;
            }

            try {
                int indiceEscolhido = Integer.parseInt(escolha);
                
                if (indiceEscolhido > 0 && indiceEscolhido <= menuEmergencias.getTamanho()) {
                    Emergencia selecionada = menuEmergencias.get(indiceEscolhido - 1);
                    exibirInstrucoes(selecionada);
                } else {
                    tratarEntradaInvalida();
                }
            } catch (NumberFormatException e) {
                tratarEntradaInvalida();
            }
        }
    }

    private static void exibirMenuPrincipal() {
        System.out.println("==================================================");
        System.out.println("          GUIA RÁPIDO DE EMERGÊNCIAS");
        System.out.println("==================================================");
        System.out.println("AVISO: Este guia NÃO substitui ajuda médica.");
        System.out.println("Ligue para 192 (SAMU) em casos graves.");
        System.out.println("--------------------------------------------------");
        System.out.println("Selecione a emergência:");
        
        for (int i = 0; i < menuEmergencias.getTamanho(); i++) {
            System.out.println("[" + (i + 1) + "] " + menuEmergencias.get(i).getTitulo());
        }
        
        System.out.println("\n[0] Sair");
        System.out.print("\nDigite sua opção: ");
    }

    private static void exibirInstrucoes(Emergencia emergencia) {
        limparTela();
        System.out.println("--- " + emergencia.getTitulo().toUpperCase() + " (Primeiros Socorros) ---");
        System.out.println("\n" + emergencia.getInstrucoes());
        System.out.println("\n--------------------------------------------------");
        System.out.println("[V] Voltar ao menu"); // (RF-05)
        System.out.print("\nPressione 'Enter' para voltar...");
        scanner.nextLine();
    }

    private static void tratarEntradaInvalida() {
        System.out.println("\nOpção inválida. Pressione 'Enter' para tentar novamente...");
        scanner.nextLine();
    }

    private static void limparTela() {
        for (int i = 0; i < 50; ++i) {
            System.out.println();
        }
    }

    private static void carregarEmergencias() {
        menuEmergencias = new ListaDuplamenteEncadeada<>();

        // 1. Desmaio/Síncope
        String instrucoesDesmaio = "1. VERIFIQUE A RESPOSTA:\n" +
                                   "   - Chame a pessoa e toque-a gentilmente no ombro.\n" +
                                   "2. VERIFIQUE A RESPIRAÇÃO:\n" +
                                   "   - Se não houver resposta, verifique se ela está respirando.\n" +
                                   "3. POSICIONE A VÍTIMA:\n" +
                                   "   - Deite-a de costas e eleve suas pernas (cerca de 30cm) para facilitar\n" +
                                   "     o fluxo de sangue para o cérebro.\n" +
                                   "   - Afrouxe roupas apertadas (cintos, colarinhos).\n" +
                                   "4. SE NÃO RESPIRAR, LIGUE 192:\n" +
                                   "   - Se a pessoa não acordar rapidamente ou não estiver respirando, \n" +
                                   "     ligue imediatamente para 192 (SAMU).";
        menuEmergencias.adicionarNoFim(new Emergencia("Desmaio/Síncope", instrucoesDesmaio));

        // 2. Queimaduras (Térmicas) - [cite: 92-105]
        String instrucoesQueimadura = "1. RESFRIE O LOCAL:\n" +
                                      "   - Coloque a área queimada sob água corrente fria (não gelada)\n" +
                                      "     por pelo menos 10 minutos.\n" +
                                      "2. NÃO USE:\n" +
                                      "   - Não aplique gelo, manteiga, óleo ou pasta de dente no local.\n" +
                                      "3. CUBRA A QUEIMADURA:\n" +
                                      "   - Use um pano limpo ou gaze estéril para cobrir a área levemente.\n" +
                                      "4. PROCURE AJUDA:\n" +
                                      "   - Queimaduras grandes, profundas ou em rosto/mãos/genitais\n" +
                                      "     precisam de avaliação médica imediata.";
        menuEmergencias.adicionarNoFim(new Emergencia("Queimaduras (Térmicas)", instrucoesQueimadura));

        // 3. Engasgo (Adulto Consciente)
        String instrucoesEngasgo = "1. INCENTIVE A TOSSE:\n" +
                                   "   - Se a pessoa estiver tossindo, incentive-a a continuar.\n" +
                                   "2. MANOBRA DE HEIMLICH:\n" +
                                   "   - Se ela não consegue tossir, falar ou respirar, posicione-se atrás dela.\n" +
                                   "   - Passe os braços ao redor da cintura dela.\n" +
                                   "   - Feche uma mão (punho) e coloque-a acima do umbigo.\n" +
                                   "   - Use a outra mão para agarrar seu punho e puxe-o para dentro e para cima,\n" +
                                   "     com um movimento forte e rápido (como um 'J').\n" +
                                   "   - Repita até que o objeto seja expelido ou a pessoa desmaie.\n" +
                                   "3. SE A PESSOA DESMAIAR, LIGUE 192:\n" +
                                   "   - Inicie manobras de RCP (Reanimação Cardiopulmonar) se souber.";
        menuEmergencias.adicionarNoFim(new Emergencia("Engasgo (Adulto Consciente)", instrucoesEngasgo));
        
        // 4. Cortes e Hemorragias (Leves)
        String instrucoesCortes = "1. LAVE AS MÃOS:\n" +
                                  "   - Antes de tudo, lave as mãos para evitar infecção.\n" +
                                  "2. LIMPE O FERIMENTO:\n" +
                                  "   - Lave o corte com água corrente e sabão neutro.\n" +
                                  "   - Remova sujeiras visíveis com uma pinça limpa (se necessário).\n" +
                                  "3. PRESSÃO DIRETA:\n" +
                                  "   - Use um pano limpo ou gaze para pressionar firmemente sobre o corte\n" +
                                  "     até o sangramento parar (pode levar alguns minutos).\n" +
                                  "4. CURATIVO:\n" +
                                  "   - Aplique uma pomada antibiótica (se tiver) e cubra com um curativo limpo.\n" +
                                  "5. PROCURE AJUDA SE:\n" +
                                  "   - O sangramento não parar, o corte for profundo ou houver sinais de infecção.";
        menuEmergencias.adicionarNoFim(new Emergencia("Cortes e Hemorragias (Leves)", instrucoesCortes));

        // 5. Convulsões
        String instrucoesConvulsoes = "1. PROTEJA A CABEÇA:\n" +
                                      "   - Não tente segurar a pessoa. Apenas ampare a cabeça dela com algo macio\n" +
                                      "     (casaco, almofada) para evitar que ela se machuque no chão.\n" +
                                      "2. AFASTE OBJETOS:\n" +
                                      "   - Limpe a área ao redor, afastando móveis ou objetos perigosos.\n" +
                                      "3. NÃO COLOQUE NADA NA BOCA:\n" +
                                      "   - Nunca tente colocar os dedos ou objetos na boca da pessoa.\n" +
                                      "     Ela não vai engolir a língua.\n" +
                                      "4. POSIÇÃO DE RECUPERAÇÃO:\n" +
                                      "   - Após a convulsão passar, vire a pessoa de lado (Posição Lateral de Segurança)\n" +
                                      "     para facilitar a respiração.\n" +
                                      "5. LIGUE 192 SE:\n" +
                                      "   - For a primeira convulsão da pessoa, durar mais de 5 minutos, ou se a\n" +
                                      "     pessoa não acordar após a crise.";
        menuEmergencias.adicionarNoFim(new Emergencia("Convulsões", instrucoesConvulsoes));
    }
}