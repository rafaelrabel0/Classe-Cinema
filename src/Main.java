public class Main {

    public static void main(String[] args) {

        System.out.println("--- Teste 1: Construtor Padrão ---");
        Cinema cinePadrao = new Cinema();
        cinePadrao.imprimirAssentos();

        System.out.println("Fileira 1 tem mais que 0 ocupados? " + cinePadrao.verificarLotacaoFileira(1, 0));

        System.out.println("\n--- Teste 2: Construtor Parametrizado ---");

        boolean[][] mapaAssentos = {
                { true, true, false, false, true },  // Fileira 1 (3 ocupados)
                { false, false, false, false, false }, // Fileira 2 (0 ocupados)
                { true, true, true, true, true }   // Fileira 3 (5 ocupados)
        };

        Cinema cineRoxy = new Cinema("Roxy Cinemas", mapaAssentos);
        cineRoxy.imprimirAssentos();

        System.out.println("Fileira 1 tem mais que 2 ocupados? " + cineRoxy.verificarLotacaoFileira(1, 2));
        System.out.println("Fileira 1 tem mais que 3 ocupados? " + cineRoxy.verificarLotacaoFileira(1, 3));
        System.out.println("Fileira 2 tem mais que 0 ocupados? " + cineRoxy.verificarLotacaoFileira(2, 0));
        System.out.println("Fileira 3 tem mais que 4 ocupados? " + cineRoxy.verificarLotacaoFileira(3, 4));
        System.out.println("Fileira 5 (inválida) tem mais que 0 ocupados? " + cineRoxy.verificarLotacaoFileira(5, 0));
    }
}