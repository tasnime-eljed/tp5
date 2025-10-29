package exercice2;

public class Pepiniere {

	private Plante[] inventaire;
	private final int MAX_PLANTES=1000;
	private int nombreDePlantes=0;
	
	public Pepiniere() {
		this.inventaire=new Plante[MAX_PLANTES];	
	}
	public void ajoutPlante(Plante plante) {
		if(this.nombreDePlantes<inventaire.length) {
			this.inventaire[this.nombreDePlantes]=plante;
			this.nombreDePlantes++;
		}
		else
			System.out.println("l'inventaire est complet : ");
	}
	public String afficherInventaire() {
		String ch="inventaire de la pepiniere : \n";
		for(int i=0;i<this.nombreDePlantes;i++) {
			if(inventaire[i] instanceof Fleur) {
				Fleur f=(Fleur)inventaire[i];
				ch+="plante #"+(i+1)+"\n"+f.description()+f.fleurir()+ "  \n";
			}else
				
			    ch+="plante #"+(i+1)+"\n"+inventaire[i].description()+"\n";
		}
		return(ch);
	}
	
	public double totalAbsorptionTotaleco2() {
		double nb=0;
		for(int i=0;i<this.nombreDePlantes;i++) {
			if(inventaire[i] instanceof Arbre ) {
				Arbre a =(Arbre) inventaire[i];
			nb+= a.absorptionco2();
		}
			}
		return (nb);
	}
	 public int compterArbresCaduques() {
		 int nb=0;
		 for(int i=0;i<this.nombreDePlantes;i++) {
			 if(inventaire[i] instanceof Arbre) {
				 Arbre a=(Arbre)inventaire[i];
				 if(a.gettype_feuillage().equals("Caduque")) {
				       nb++;
			 }
			 }
			
		 }
		 return nb;
	 }
	
}
