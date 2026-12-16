package PatronDecorator;

public class DecorateurDiLuminosite extends DecorateurFenetre {

	public DecorateurDiLuminosite(Fenetre fenetre) {
		super(fenetre);
	}

	public void dessiner() {
		super.dessiner();
		DiminuerLuminosite();
	}

	public void decrire() {
		super.decrire();
		System.out.println("  + luminosite diminuee");
	}

	public void DiminuerLuminosite() {
		System.out.println("  Luminosite diminuee");
	}
}
