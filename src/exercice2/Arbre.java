package exercice2;

public class Arbre extends Plante {

	private String type_feuillage;
	private final double absorMoyenne=22;
	
	public Arbre(String nom,double hauteur,int age,double prix,String type_feuillage) {
		super(nom, hauteur,age, prix);
		this.type_feuillage=type_feuillage;
	}
	
	
	public String description() {
		return(super.toString()+"  type feuillage : "+this.type_feuillage +"   absorption de co2 Moyenne : "+ this.absorMoyenne);
	}
	
	public double absorptionco2() {
		if(this.hauteur>50) {
			return(this.absorMoyenne*3);
		}else 
			return(this.absorMoyenne);
	}
	public String gettype_feuillage() {
		return (this.type_feuillage);
	}
}
