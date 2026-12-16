package PatronDecorator;

public class FenetreSimple implements Fenetre {

	public void dessiner() {
		System.out.println("Dessin d'une fenetre simple");
	}

	public void decrire() {
		System.out.println("Fenetre simple affichant du texte");
	}
}
