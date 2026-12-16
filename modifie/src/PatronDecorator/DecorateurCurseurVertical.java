package PatronDecorator;

public class DecorateurCurseurVertical extends DecorateurFenetre {

	public DecorateurCurseurVertical(Fenetre fenetre) {
		super(fenetre);
	}

	public void dessiner() {
		super.dessiner();
		DessinerCurseurVertical();
	}

	public void decrire() {
		super.decrire();
		System.out.println("  + avec curseur vertical");
	}

	public void DessinerCurseurVertical() {
		System.out.println("  Dessin du curseur vertical");
	}
}
