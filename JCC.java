package JCC;

public class JCC {
	private Film[] competition;
	private int annee;
	public static final int NBFMAX=30;
	private int nbF=0;
	public JCC(int annee, int nbF) {
		this.nbF=nbF;
		this.annee=annee;
		this.competition=new Film[NBFMAX];
	}
	public void ajoutFilm(Film f) {
		if(this.nbF<NBFMAX) {
			competition[this.nbF]=f;
			this.nbF++;
		}
		else {
			System.out.println("La competition est au complet");
		}
	}
	public void listeFilmsJCC() {
		for(int i=0;i<nbF;i++) {
			System.out.println(competition[i].toString());
		}
	}
	public float totalVenteBilletsJCC()  {
		float s=0;
		for(int i=0;i<nbF;i++) {
			s=s+competition[i].totalVenteBillets(); 
		}
		return s;
	}
	public static void main(String args[]) {
		JCC j=new JCC(2021,0);
		Documentaire f1=new Documentaire("Le dernier refuge","Ousman","Mali",86,"La guerre civile");
		f1.setNbPlace(30);
		Film f2=new Film("Insurrection","Jilani Saadi","Tunisie",105);
		f2.setNbPlace(45);
		j.ajoutFilm(f1);
		f1.setNbEtudiant(9);
		j.ajoutFilm(f2);
		f2.setNbEtudiant(17);
		j.listeFilmsJCC();
		System.out.println("Le montant des ventes de billets pour les JCC "+j.totalVenteBilletsJCC()+"DT");
	}
}