package exercice2;

public class Plante {

	protected String nom;
	protected double hauteur;
	protected int age ;
	protected double prix;
	
	public Plante(String nom,double hauteur,int age,double  prix) {
		this.nom=nom;
		this.age=age;
		this.hauteur=hauteur;
		this.prix=prix;
	}
	
	public String  toString() {
		return ("nom : "+this.nom+ " hauteur : "+this.hauteur+" age : "+this.age+" prix : "+this.prix+" dinars ." );
	}
	public String description() {
		return (this.toString());
	}
	 
	public void setnom(String nom) {
		 this.nom=nom;
	 }
	
}
