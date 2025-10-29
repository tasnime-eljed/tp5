package exercice2;

public class programme {

	public static void main(String[] args) {
	System.out.println(" pépiniére green hands :  \n");
	Pepiniere p=new Pepiniere();
	Fleur rose = new Fleur(null,30,12,15.99,"rouge",2);
	Fleur tulipe =new Fleur("tulip",20,8,12.99,"jaune",4);
	Arbre  chene =new Arbre("chene",200,60,89.99,"Caduque");
	Arbre sapin =new Arbre("sapin",150,30,59.99,"parsistant");
	rose.setnom("rose");
	System.out.println("la  "+rose.getname()+"   a la couleur   "+rose.getcouleur());
	p.ajoutPlante(rose);
	p.ajoutPlante(sapin);
	p.ajoutPlante(chene);
	p.ajoutPlante(tulipe);
	System.out.println(p.afficherInventaire());
	System.out.println( "totale absorption co2  : "+p.totalAbsorptionTotaleco2());
	System.out.println("nombre d'arbres caduques dans la pepiniére : "+p.compterArbresCaduques());
	}

}
