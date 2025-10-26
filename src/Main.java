import java.util.*;
import java.util.function.Predicate;


public class Main {


    public static <T> void afficherListe(List<T> liste) {
        for (T element : liste) {
            System.out.println(element);
        }
    }


    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> resultat = new ArrayList<>();
        for (T element : liste) {
            if (critere.test(element)) {
                resultat.add(element);
            }
        }
        return resultat;
    }

    public static void trierMedia(List<Media> liste) {
        liste.sort(
                Comparator
                        .comparing(Media::getAnneePublication)
                        .reversed()
                        .thenComparing(Media::getTitre, String.CASE_INSENSITIVE_ORDER)
        );
        System.out.println(liste);
    }

    public static void trierLivre(List<Media> medias) {
        List<Livre> livres = new ArrayList<>();
        for (Media m : medias) {
            if (m instanceof Livre) {
                livres.add((Livre) m);
            }
        }

        livres.sort(
                Comparator
                        .comparing(Livre::getAuteur, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(Media::getTitre, String.CASE_INSENSITIVE_ORDER)
        );
        System.out.println(livres);
    }

    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        destination.clear();
        destination.addAll(source);
    }

    public static Set<Media> mediasEmpruntesSansDoublons(Map<Membre, List<Media>> emprunts) {
        Set<Media> tousLesMedias = new HashSet<>();

        for (Map.Entry<Membre, List<Media>> entry : emprunts.entrySet()) {
            List<Media> listeMedias = entry.getValue();
            if (listeMedias != null) {
                tousLesMedias.addAll(listeMedias);
            }
        }

        return tousLesMedias;
    }

    public static void main(String[] args) {

        Livre livre1 = new Livre("Loi du pouvoir", 2015, "Siphano", 15);
        Livre livre2 = new Livre("Frigiel et fluffy", 2016, "Frigiel", 16);
        Livre livre3 = new Livre("le roi de la jungle", 2017, "Zelvac", 17);
        CD cd1 = new CD("djomb", 2000, "bosh", 11);
        CD cd2 = new CD("djadja", 2001, "aya", 12);
        CD cd3 = new CD("coco", 2002, "wejdene", 13);

        Set<Membre> ms = new HashSet<>();
        Membre membre1 = new Membre("Alexia", 1);
        Membre membre2 = new Membre("Leticia", 2);
        Membre membre3 = new Membre("Rosaline", 3);
        Membre membre4 = new Membre("Marie-Paul Yvette", 4);

        List<Media> medias1 = new ArrayList<>();
        List<Media> medias2 = new ArrayList<>();
        List<Media> medias3 = new ArrayList<>();

        Map<Membre, List<Media>> emprunts = new HashMap<>();

        medias1.add(cd1);
        medias1.add(livre1);
        medias1.add(cd2);

        medias3.add(livre2);
        medias3.add(cd1);

        ms.add(membre1);
        ms.add(membre2);
        ms.add(membre3);
        ms.add(membre4);

        emprunts.put(membre1, medias1);
        emprunts.put(membre2, medias3);

        /// prints

        System.out.println("Afficher un medias");
        afficherListe(medias1);

        List<Media> mediasApres2010 = filtrer(medias1, m -> m.getAnneePublication() > 2010);
        System.out.println("Médias après 2010 :");
        afficherListe(mediasApres2010);

        List<Membre> membresFiltres = filtrer(new ArrayList<>(ms), m -> m.getNom().startsWith("A"));
        System.out.println("Membres avec un A :");
        afficherListe(membresFiltres);

        System.out.println("trie Livres:");
        trierLivre(medias1);
        System.out.println("trie Media annee et ensuite titre :");
        trierMedia(medias1);

        Set<Media> mediasSansDouble = mediasEmpruntesSansDoublons(emprunts);
        System.out.println("Médias empruntés sans doublons :");
        afficherListe(new ArrayList<>(mediasSansDouble));

        List<Media> livres = filtrer(medias1, m -> m instanceof Livre);
        System.out.println("Médias de type Livre :");
        afficherListe(livres);


    }
}


