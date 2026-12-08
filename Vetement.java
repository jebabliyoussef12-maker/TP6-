/** Catégorie d'article : vêtement (avec une taille). À adapter à vos TP précédents. */
public class Vetement extends Article {
    private int taille;

    public Vetement(String ref, String nom, double prix, int taille) {
        super(ref, nom, prix);
        this.taille = taille;
    }

    public int getTaille() { return taille; }
}
