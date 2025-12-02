import java.sql.Connection;
import java.util.Random;
import java.util.Scanner;

public class Main {

    static final int BOMBA = -1;

    public static void main(String[] args) throws Exception {
        Scanner entrada = new Scanner(System.in);

        // --- LOGIN / MENU ---
        int opcao = 0;
        String jogador = " ";
        boolean iniciar = false;
        int segundos = 0;
        int pontos = 0;
        int totalFinal = 0;

        System.out.println("!====== CAMPO MINADO ======!");

        while (!iniciar) {
            System.out.println();
            System.out.println(Cor.AZUL + Cor.NEGRITO + "╔══════════════════════════════════╗" + Cor.RESETAR);
            System.out.println(Cor.AZUL + Cor.NEGRITO + "║           MENU  INICIAL          ║" + Cor.RESETAR);
            System.out.println(Cor.AZUL + Cor.NEGRITO + "╚══════════════════════════════════╝" + Cor.RESETAR);
            System.out.println();

            System.out.println(Cor.VERDE   + " [1] " + Cor.BRANCO + "Jogar");
            System.out.println(Cor.VERDE   + " [2] " + Cor.BRANCO + "Regras");
            System.out.println(Cor.VERDE   + " [3] " + Cor.BRANCO + "Como funciona o jogo");
            System.out.println(Cor.VERDE   + " [4] " + Cor.BRANCO + "Ranking");
            System.out.println(Cor.VERMELHO + " [5] " + Cor.BRANCO + "Sair");
            System.out.println();

            System.out.print(Cor.AMARELO + "→ Escolha uma opção: " + Cor.RESETAR);
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println();
                    System.out.print(Cor.AMARELO + "Digite seu nome: " + Cor.RESETAR);
                    jogador = entrada.nextLine();

                    if (jogador.isEmpty()) {
                        System.out.println(Cor.VERMELHO + "Nome vazio. Tente novamente." + Cor.RESETAR);
                    } else {
                        System.out.println(Cor.VERDE + "Bem-vindo, " + Cor.BRANCO + jogador + Cor.VERDE + "! Boa sorte!" + Cor.RESETAR);
                        iniciar = true;
                    }
                    break;
                case 2:
                    System.out.println();
                    System.out.println(Cor.ROXO + Cor.NEGRITO + "╔══════════════════════════════╗" + Cor.RESETAR);
                    System.out.println(Cor.ROXO + Cor.NEGRITO + "║         REGRAS DO JOGO       ║" + Cor.RESETAR);
                    System.out.println(Cor.ROXO + Cor.NEGRITO + "╚══════════════════════════════╝" + Cor.RESETAR);
                    System.out.println();

                    System.out.println(Cor.AMARELO + "- " + Cor.BRANCO + "Existem bombas escondidas no tabuleiro.");
                    System.out.println(Cor.AMARELO + "- " + Cor.BRANCO + "Abra todas as células sem bomba para vencer.");
                    System.out.println(Cor.AMARELO + "- " + Cor.BRANCO + "Números indicam bombas próximas.");
                    System.out.println(Cor.AMARELO + "- " + Cor.BRANCO + "Use bandeiras para marcar suspeitas.");
                    System.out.println();
                    break;
                case 3:
                    System.out.println();
                    System.out.println(Cor.AZUL + Cor.NEGRITO + "╔══════════════════════════════╗" + Cor.RESETAR);
                    System.out.println(Cor.AZUL + Cor.NEGRITO + "║       COMO FUNCIONA?         ║" + Cor.RESETAR);
                    System.out.println(Cor.AZUL + Cor.NEGRITO + "╚══════════════════════════════╝" + Cor.RESETAR);
                    System.out.println();

                    System.out.println(Cor.CIANO + "1" + Cor.BRANCO + " - Escolha uma célula (linha e coluna).");
                    System.out.println(Cor.CIANO + "2" + Cor.BRANCO + " - Escolha entre abrir ou colocar bandeira.");
                    System.out.println(Cor.CIANO + "3" + Cor.BRANCO + " - Se abrir uma bomba, você perde.");
                    System.out.println(Cor.CIANO + "4" + Cor.BRANCO + " - Abra todas as células seguras para vencer.");
                    System.out.println();
                    break;
                case 4:
                    BancoDados.mostrarTop10();
                    break;

                case 5:
                    entrada.close();
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        // --- ESCOLHA DO NÍVEL ---
        int linhas = 0;
        int colunas = 0;
        int minas = 0;
        int nivelEscolhido = 0;
        int multiplicador = 1;

        while (nivelEscolhido == 0) {
            System.out.println();
            System.out.println(Cor.AZUL + Cor.NEGRITO + "╔════════════════════════════════════════╗" + Cor.RESETAR);
            System.out.println(Cor.AZUL + Cor.NEGRITO + "║     ESCOLHA O NÍVEL DE DIFICULDADE     ║" + Cor.RESETAR);
            System.out.println(Cor.AZUL + Cor.NEGRITO + "╚════════════════════════════════════════╝" + Cor.RESETAR);
            System.out.println();

            System.out.println(Cor.VERDE   + " [1] " + Cor.BRANCO + "Fácil "   + Cor.CIANO + "(6x6, 5 bombas)"   + Cor.RESETAR);
            System.out.println(Cor.VERDE   + " [2] " + Cor.BRANCO + "Médio "   + Cor.CIANO + "(8x8, 10 bombas)"  + Cor.RESETAR);
            System.out.println(Cor.VERDE   + " [3] " + Cor.BRANCO + "Difícil " + Cor.CIANO + "(10x10, 20 bombas)"+ Cor.RESETAR);
            System.out.println(Cor.VERMELHO + " [4] " + Cor.BRANCO + "Sair do jogo" + Cor.RESETAR);
            System.out.println();

            System.out.print(Cor.AMARELO + "→ Opção: " + Cor.RESETAR);
            int opcaoNivel = entrada.nextInt();

            if (opcaoNivel == 1 ) {
                linhas = 6;
                colunas = 6;
                minas = 5;
                multiplicador = 1;
                nivelEscolhido = 1;
            } else if (opcaoNivel == 2) {
                linhas = 8;
                colunas = 8;
                minas = 10;
                multiplicador = 2;
                nivelEscolhido = 2;
            } else if (opcaoNivel == 3) {
                linhas = 10;
                colunas = 10;
                minas = 20;
                multiplicador = 3;
                nivelEscolhido = 3;
            } else {
                System.out.println("Opção inválida!");
            }
        }

        Animacao.animacao(nivelEscolhido);

        // --- SISTEMA DE PONTUAÇÃO ---
        pontos = 0;

        int inicio = (int) System.currentTimeMillis(); // tempo começou

        // --- CONFIGURAÇÃO DO JOGO ---
        int[][] campo = new int[linhas][colunas];
        String[][] visivel = new String[linhas][colunas];

        for (int l = 0; l < linhas; l++) {
            for (int c = 0; c < colunas; c++) {
                campo[l][c] = 0;
                visivel[l][c] = "#";
            }
        }

        // Colocar bombas
        Random rnd = new Random();
        int colocadas = 0;
        while (colocadas < minas) {
            int l = rnd.nextInt(linhas);
            int c = rnd.nextInt(colunas);
            if (campo[l][c] != BOMBA) {
                campo[l][c] = BOMBA;
                colocadas++;
            }
        }

        // Calcular números ao redor
        for (int l = 0; l < linhas; l++) {
            for (int c = 0; c < colunas; c++) {
                if (campo[l][c] == BOMBA) continue;
                int contador = 0;

                for (int lv = l - 1; lv <= l + 1; lv++) {
                    for (int cv = c - 1; cv <= c + 1; cv++) {
                        if (lv >= 0 && lv < linhas && cv >= 0 && cv < colunas) {
                            if (campo[lv][cv] == BOMBA) contador++;
                        }
                    }
                }
                campo[l][c] = contador;
            }
        }

        // --- LOOP PRINCIPAL ---
        boolean fim = false;

        while (!fim) {

            System.out.println();
            System.out.println(Cor.NEGRITO + Cor.AZUL + "╔════════════════════════════════════╗" + Cor.RESETAR);
            System.out.println(Cor.NEGRITO + Cor.AZUL + "║=---    --= CAMPO MINADO =--    ---=║" + Cor.RESETAR);
            System.out.println(Cor.NEGRITO + Cor.AZUL + "╚════════════════════════════════════╝" + Cor.RESETAR);

            System.out.println("Seu score atual: " + pontos);

            // Mostrar campo
            System.out.print("    ");
            for (int c = 0; c < colunas; c++)
                System.out.print((c + 1) + "  ");
            System.out.println();

            for (int l = 0; l < linhas; l++) {
                if (l + 1 < 10) System.out.print((l + 1) + "  ");
                else System.out.print((l + 1) + " ");
                if (l + 1 < 11) System.out.print(Cor.AZUL + "|" + Cor.RESETAR);
                for (int c = 0; c < colunas; c++)
                    System.out.print(visivel[l][c] + "  ");
                System.out.println();
            }


            // Jogada
            System.out.print(Cor.VERDE   + "[1] " + Cor.BRANCO + "Abrir" + Cor.VERDE   + "  \n[2] " + Cor.BRANCO + "Bandeira\n");
            System.out.print("Digite a opção: ");
            int acao = entrada.nextInt();

            // --- Validação da ação ---
            if (acao != 1 && acao != 2) {
                System.out.println(Cor.VERMELHO + "⚠ Opção inválida! Digite 1 ou 2.");
                continue;
            }

            System.out.print("Linha: ");
            int linha = entrada.nextInt() - 1;
            System.out.print("Coluna: ");
            int coluna = entrada.nextInt() - 1;

            if (linha < 0 || linha >= linhas || coluna < 0 || coluna >= colunas) {
                System.out.println(Cor.VERMELHO +"Coordenada inválida!");
                continue;
            }

            // ABRIR
            if (acao == 1) {
                if (campo[linha][coluna] == BOMBA) {
                    System.out.println("💥 BOMBA! Você perdeu!");

                    int fimTempo = (int) System.currentTimeMillis();
                    segundos = (fimTempo - inicio) / 1000;

                    totalFinal = pontos * multiplicador;

                    System.out.println(Cor.NEGRITO + Cor.AZUL + "\n========= CAMPO COMPLETO =========" + Cor.RESETAR);

                    System.out.print("    ");
                    for (int c = 0; c < colunas; c++)
                        System.out.print((c + 1) + "  ");
                    System.out.println();

                    for (int l = 0; l < linhas; l++) {
                        if (l + 1 < 10) System.out.print((l + 1) + "  ");
                        else System.out.print((l + 1) + " ");
                        System.out.print("|");

                        for (int c = 0; c < colunas; c++) {
                            if (campo[l][c] == BOMBA) {
                                System.out.print("💣 ");
                            } else {
                                System.out.print(campo[l][c] + "  ");
                            }
                        }
                        System.out.println();
                    }

                    System.out.println(Cor.NEGRITO + Cor.AZUL + "==================================\n" + Cor.RESETAR);


                    System.out.println("Tempo total: " + segundos + " segundos");
                    System.out.println("Pontuação final: " + totalFinal);
                    BancoDados.inserirBanco(jogador, totalFinal, segundos, nivelEscolhido);
                    return;

                } else {
                    if (visivel[linha][coluna].equals("#")) {
                        pontos += 10;
                    }
                    visivel[linha][coluna] = String.valueOf(campo[linha][coluna]);
                }

                // BANDEIRA
            } else {
                if (visivel[linha][coluna].equals("#")) {
                    visivel[linha][coluna] = Cor.VERDE + "B";

                    if (campo[linha][coluna] == BOMBA) pontos += 50;
                    else pontos -= 20;
                }
            }

            // Verificar vitória
            boolean venceu = true;
            for (int l = 0; l < linhas; l++) {
                for (int c = 0; c < colunas; c++) {
                    if (campo[l][c] != BOMBA && visivel[l][c].equals("#")) {
                        venceu = false;
                    }
                }
            }

            if (venceu) {
                System.out.println(" 🎉 PARABÉNS! VOCÊ VENCEU! 🎉");

                int fimTempo = (int) System.currentTimeMillis();
                segundos = (fimTempo - inicio) / 1000;

                int bonusTempo = (int)(1000.0 / (segundos + 1));

                System.out.println(Cor.NEGRITO + Cor.AZUL + "\n========= CAMPO COMPLETO =========" + Cor.RESETAR);

                System.out.print("    ");
                for (int c = 0; c < colunas; c++)
                    System.out.print((c + 1) + "  ");
                System.out.println();

                for (int l = 0; l < linhas; l++) {
                    if (l + 1 < 10) System.out.print((l + 1) + "  ");
                    else System.out.print((l + 1) + " ");
                    System.out.print("|");

                    for (int c = 0; c < colunas; c++) {
                        if (campo[l][c] == BOMBA) {
                            System.out.print("💣 ");
                        } else {
                            System.out.print(campo[l][c] + "  ");
                        }
                    }
                    System.out.println();
                }

                System.out.println(Cor.NEGRITO + Cor.AZUL + "==================================\n" + Cor.RESETAR);


                System.out.println("Tempo total: " + segundos + " segundos");
                System.out.println("Bônus de tempo: " + bonusTempo);
                System.out.println("Multiplicador: x" + multiplicador);
                System.out.println("Pontuação final: " + totalFinal);
                BancoDados.inserirBanco(jogador, totalFinal, segundos, nivelEscolhido);
                fim = true;
            }
        }

    }
}
