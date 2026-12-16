package PatronDecorator;

public class DecorateurCurseurOblique extends DecorateurFenetre {

	public DecorateurCurseurOblique(Fenetre fenetre) {
		super(fenetre);
	}

	public void dessiner() {
		super.dessiner();
		DessinerCurseurOblique();
	}

	public void decrire() {
		super.decrire();
		System.out.println("  + avec curseur oblique");
	}

	public void DessinerCurseurOblique() {
		System.out.println("  Dessin du curseur oblique");
	}
}
