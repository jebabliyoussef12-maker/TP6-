/** Catégorie d'article : électronique (avec une garantie en mois). À adapter à vos TP précédents. */
public class Electronique extends Article {
    private int garantieMois;

    public Electronique(String ref, String nom, double prix, int garantieMois) {
        super(ref, nom, prix);
        this.garantieMois = garantieMois;
    }

    public int getGarantieMois() { return garantieMois; }
}
