package PatronDecorator;

public class DecorateurAgLuminosite extends DecorateurFenetre {

	public DecorateurAgLuminosite(Fenetre fenetre) {
		super(fenetre);
	}

	public void dessiner() {
		super.dessiner();
		AugmenterLuminosite();
	}

	public void decrire() {
		super.decrire();
		System.out.println("  + luminosite augmentee");
	}

	public void AugmenterLuminosite() {
		System.out.println("  Luminosite augmentee");
	}
}
