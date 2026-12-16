package PatronDecorator;

public class DecorateurCurseurHorizontal extends DecorateurFenetre {

	public DecorateurCurseurHorizontal(Fenetre fenetre) {
		super(fenetre);
	}

	public void dessiner() {
		super.dessiner();
		DessinerCurseurHorizontal();
	}

	public void decrire() {
		super.decrire();
		System.out.println("  + avec curseur horizontal");
	}

	public void DessinerCurseurHorizontal() {
		System.out.println("  Dessin du curseur horizontal");
	}
}
