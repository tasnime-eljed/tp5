package exercice2;

public class Fleur extends Plante{
   private String couleur ;
   private int moisF;
   
   
   public Fleur(String nom,double hauteur,int age,double prix,String couleur ,int moisF) {
		super(nom, hauteur,age, prix);
		this.couleur=couleur;
		this.moisF=moisF;
   }
   
   
   public String description() {
	   return (super.toString()+" couleur : "+ this.couleur+"   moiF : "+this.moisF );
	   
   }
   
   public String  fleurir() {
	   if(this.moisF==4 || this.moisF==5 || this.moisF==6) {
		   return("     la fleur est en fleurs");
	   }else
		   return("     la fleur n'est pas en fleurs");
   }
    public String getcouleur() {
    	return this.couleur;
    }
    public String getname() {
    	return this.nom;
    }
    
    
}
