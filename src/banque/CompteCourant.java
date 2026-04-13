package banque;

public class CompteCourant extends Compte {
    private double decouvertAutorise;

    public CompteCourant(String numero, String titulaire, double solde, double decouvertAutorise) {
        super(numero, titulaire, solde);
        this.decouvertAutorise = decouvertAutorise;
    }
    public void retirer(double montant) {
        if (solde + decouvertAutorise >= montant) {
            solde -= montant;
        } else {
            System.out.println("Dépassement du découvert !");
        }
    }
    public void afficher() {
        super.afficher();
        System.out.println("Découvert autorisé: " + decouvertAutorise);
    }
}