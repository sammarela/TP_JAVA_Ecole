package Ecole;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Etudiant e1 = new Etudiant(
            "Ali", "Ahmed", "ali@gmail.com", "E001"
        );

        Etudiant e2 = new Etudiant(
            "Sara", "Amine", "sara@gmail.com", "E002"
        );

        e1.ajouterNote(15);
        e1.ajouterNote(17);

        e2.ajouterNote(18);
        e2.ajouterNote(16);

        Enseignant p1 = new Enseignant(
            "Mohamed", "Sami", "sami@gmail.com",
            "Java", 20
        );

        Enseignant p2 = new Enseignant(
            "Amira", "Nour", "amira@gmail.com",
            "Base de donnees", 15
        );

        Personne[] personnes = {e1, e2, p1, p2};

        for (int i = 0; i < personnes.length; i++) {

            personnes[i].AfficherInfos();

            System.out.println("-------------------");
        }
        
        
        Cours c = new Cours("POO Java", p1);

        c.ajouterEtudiant(e1);
        c.ajouterEtudiant(e2);

        c.afficherMeilleurEtudiant();

     
}

}
