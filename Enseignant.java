package Ecole;

public class Enseignant extends Personne{
	
	  private String specialite;
	  private int nbHeures;
	  
	  public Enseignant(String nom, String prenom, String email,
              String specialite, int nbHeures) {

      super(nom, prenom, email);

      this.specialite = specialite;
      this.nbHeures = nbHeures;
      
	  }

	  @Override
	  public String getRoles() {
		  return "Enseignant";
	  }
	  
	  @Override
	  public void AfficherInfos() {
		  super.AfficherInfos();
		  
		  System.out.println("Specialité est : " + this.specialite + " et le nombre des heures est " + this.nbHeures);
		  
	  }
}
