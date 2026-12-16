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

		// nouveau decorateur : curseur oblique, combine avec la luminosite augmentee
		System.out.println("--- Fenetre avec curseur oblique et luminosite augmentee ---");
		Fenetre f3 = new DecorateurAgLuminosite(new DecorateurCurseurOblique(new FenetreSimple()));
		f3.dessiner();
		f3.decrire();

		// tous les decorateurs empiles
		System.out.println("--- Fenetre avec trois curseurs ---");
		Fenetre f4 = new DecorateurCurseurOblique(
				new DecorateurCurseurHorizontal(new DecorateurCurseurVertical(new FenetreSimple())));
		f4.dessiner();
		f4.decrire();
	}
}
