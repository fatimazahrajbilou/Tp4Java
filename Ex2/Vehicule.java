package Ex2;

public class Vehicule {
	protected String marque;
	public Vehicule(String marque)
	{
		this.marque=marque;
	}
	public void afficherMarque()
	{
		System.out.println("La marque de cette vehicule est "+this.marque);
	}
	public void demarrer()
	{
		System.out.println("la vehicule de marque "+this.marque+" demarre");
	}
	public void arreter()
	{
		System.out.println("la vehicule de marque "+this.marque+" arrete");
	}
}
