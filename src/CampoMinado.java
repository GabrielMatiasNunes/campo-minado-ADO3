import java.util.Random;
import java.util.Scanner;

public class CampoMinado {

    public static void imprimirMatriz(char[][] tabuleiro) {
        for (int i = 0; i < tabuleiro.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < tabuleiro[i].length; j++) {
                System.out.print(tabuleiro[i][j] + " ");
            }
            System.out.println("]");
        }
    }
    public static boolean bombaAoRedor(int[][] matriz, int linha, int coluna) {

        int linhas = matriz.length;
        int colunas = matriz[0].length;

        for (int i = linha - 1; i <= linha + 1; i++) {
            for (int j = coluna - 1; j <= coluna + 1; j++) {

                
                if (i >= 0 && i < linhas && j >= 0 && j < colunas) {

                   
                    if (i == linha && j == coluna) {
                        continue;
                    }

                   
                    if (matriz[i][j] == -1) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);
        Random random = new Random();

        int linhas, colunas, bombas;

        do {
            System.out.print("Digite o número de linhas: ");
            linhas = leia.nextInt();

            System.out.print("Digite o número de colunas: ");
            colunas = leia.nextInt();

            if (linhas < 2 || colunas < 2) {
                System.out.println("A matriz deve ser no mínimo 2x2!");
            }

        } while (linhas < 2 || colunas < 2);

        int totalCelulas = linhas * colunas;

        do {
            System.out.print("Digite a quantidade de bombas: ");
            bombas = leia.nextInt();

            if (bombas <= 0 || bombas >= totalCelulas) {
                System.out.println("Quantidade inválida!");
            }

        } while (bombas <= 0 || bombas >= totalCelulas);

        
        int[][] matriz = new int[linhas][colunas];

        
        char[][] tabuleiro = new char[linhas][colunas];

       
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                tabuleiro[i][j] = '_';
            }
        }
   

        int bombasColocadas = 0;

        while (bombasColocadas < bombas) {

            int i = random.nextInt(linhas);
            int j = random.nextInt(colunas);

            
            if (matriz[i][j] != -1) {
                matriz[i][j] = -1;
                bombasColocadas++;
            }
        }


        int pontuacao = 0;
        int maxPontos = totalCelulas - bombas;

        boolean gameOver = false;

        System.out.println("\n=== CAMPO MINADO ===");

        while (!gameOver && pontuacao < maxPontos) {

            imprimirMatriz(tabuleiro);

            System.out.print("\nEscolha a linha: ");
            int linha = leia.nextInt();

            System.out.print("Escolha a coluna: ");
            int coluna = leia.nextInt();

           
            if (linha < 0 || linha >= linhas || coluna < 0 || coluna >= colunas) {
                System.out.println("Posição inválida!");
                continue;
            }
           
            if (tabuleiro[linha][coluna] == 'x') {
                System.out.println("Essa posição já foi escolhida!");
                continue;
            }
          
            if (matriz[linha][coluna] == -1) {

                tabuleiro[linha][coluna] = 'b';
                gameOver = true;

            } else {

                tabuleiro[linha][coluna] = 'x';
                pontuacao++;
  
                if (bombaAoRedor(matriz, linha, coluna)) {
                    System.out.println("Cuidado: bomba próxima!");
                }
            }
        }

        System.out.println("\n=== RESULTADO FINAL ===");

        imprimirMatriz(tabuleiro);

        if (pontuacao == maxPontos) {
            System.out.println("Parabéns, você ganhou o jogo!");
        } else {
            System.out.println("Game Over!");
        }

        System.out.println("Pontuação: " + pontuacao);

        
    }
}