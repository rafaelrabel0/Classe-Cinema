public class Cinema {

    private String nomeCinema;
    private boolean[][] assentos;

    public Cinema() {
        this.nomeCinema = "Cinema Desconhecido";
        this.assentos = new boolean[5][5];
    }

    public Cinema(String nomeCinema, boolean[][] assentos) {
        this.nomeCinema = nomeCinema;
        this.assentos = assentos;
    }

    public void imprimirAssentos() {
        System.out.println("Cinema: " + this.nomeCinema);
        System.out.println("Mapa de Assentos (O=Ocupado, L=Livre):");

        if (assentos == null) {
            System.out.println("Mapa de assentos não inicializado.");
            return;
        }

        for (int i = 0; i < assentos.length; i++) {
            System.out.print("Fileira " + (i + 1) + ": ");
            if (assentos[i] == null) {
                System.out.println("[Fileira nula]");
                continue;
            }
            for (int j = 0; j < assentos[i].length; j++) {
                if (assentos[i][j]) {
                    System.out.print("O ");
                } else {
                    System.out.print("L ");
                }
            }
            System.out.println();
        }
    }

    public boolean verificarLotacaoFileira(int fileira, int limiteOcupacao) {
        int indiceFileira = fileira - 1;

        if (assentos == null || indiceFileira < 0 || indiceFileira >= assentos.length || assentos[indiceFileira] == null) {
            System.err.println("Erro: Fileira " + fileira + " é inválida.");
            return false;
        }

        int ocupados = 0;
        for (int j = 0; j < assentos[indiceFileira].length; j++) {
            if (assentos[indiceFileira][j]) {
                ocupados++;
            }
        }

        return ocupados > limiteOcupacao;
    }
}