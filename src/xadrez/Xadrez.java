package xadrez;



public class Xadrez {
	public static void main(String[] args) {
		System.out.println("*************************************");
        System.out.println("*Guilherme Gomes Nunes e Samuel felix - 0024137 e 0023745");
        System.out.println("*Classe GGN - ");
        System.out.println("*************************************");

        Peca rei = new Peca();
        rei.nome = "Rei";
        rei.movimento = "uma casa em qualquer direção";

        Peca dama = new Peca();
        dama.nome = "Dama";
        dama.movimento = "em qualquer direção, por qualquer número de casas";

        Peca bispo = new Peca();
        bispo.nome = "Bispo";
        bispo.movimento = "diagonal, por qualquer número de casas";

        Peca cavalo = new Peca();
        cavalo.nome = "Cavalo";
        cavalo.movimento = "em 'L', duas casas em uma direção e uma casa perpendicular";

        Peca torre = new Peca();
        torre.nome = "Torre";
        torre.movimento = "em linha reta, na horizontal ou vertical, por qualquer número de casas";

        Peca peao = new Peca();
        peao.nome = "Peão";
        peao.movimento = "uma casa para frente, exceto no primeiro movimento, quando pode mover duas casas";

        // Chamando o método mostrarMovimento para todas as peças
        rei.mostrarMovimento();
        dama.mostrarMovimento();
        bispo.mostrarMovimento();
        cavalo.mostrarMovimento();
        torre.mostrarMovimento();
        peao.mostrarMovimento();
    }

	}


