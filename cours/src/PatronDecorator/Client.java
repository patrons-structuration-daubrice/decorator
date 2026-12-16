package PatronDecorator;

public class Client {

	public static void main(String[] args) {
		// fenetre simple
		Fenetre f1 = new FenetreSimple();
		f1.dessiner();
		f1.decrire();

		// fenetre avec curseur vertical et curseur horizontal
		System.out.println("--- Fenetre avec defilement vertical et horizontal ---");
		Fenetre f2 = new DecorateurCurseurHorizontal(new DecorateurCurseurVertical(new FenetreSimple()));
		f2.dessiner();
		f2.decrire();

		// fenetre avec curseur vertical et luminosite augmentee
		System.out.println("--- Fenetre avec curseur vertical et luminosite augmentee ---");
		Fenetre f3 = new DecorateurAgLuminosite(new DecorateurCurseurVertical(new FenetreSimple()));
		f3.dessiner();
		f3.decrire();

		// fenetre avec luminosite diminuee
		System.out.println("--- Fenetre avec luminosite diminuee ---");
		Fenetre f4 = new DecorateurDiLuminosite(new FenetreSimple());
		f4.dessiner();
		f4.decrire();
	}
}
