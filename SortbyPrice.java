import java.util.Comparator;

/** Comparateur d'éléments selon le prix de l'article (interface Comparator). */
public class SortbyPrice implements Comparator<Element> {
    @Override
    public int compare(Element a, Element b) {
        // Version fournie : (int) Math.ceil(a.getPrixArticle() - b.getPrixArticle());
        // Elle peut renvoyer 0 pour deux prix proches (ex. ceil(-0.3) = 0).
        // Double.compare est exact.
        return Double.compare(a.getPrixArticle(), b.getPrixArticle());
    }
}
