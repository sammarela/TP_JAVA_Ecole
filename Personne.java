package Ecole;

public abstract class Personne {
	private String nom;
    private String prenom;
    private String email;

	    public Personne() {
	    }

	    public Personne(String nom, String prenom, String email) {
	        this.nom = nom;
	        this.prenom = prenom;
	        this.email = email;
	    }

	    public String getNom() {
	        return nom;
	    }

	    public void setNom(String nom) {
	        this.nom = nom;
	    }

	    public String getPrenom() {
	        return prenom;
	    }

	    public void setPrenom(String prenom) {
	        this.prenom = prenom;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public abstract String getRoles();

	    public void AfficherInfos(){
	        System.out.println("le nom est : " + this.nom + " le prenom est: " + this.prenom + " le role est : " + this.getRoles());
	    }
}
