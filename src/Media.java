public abstract class Media
{
    private String titre;
    private int anneePublication;

    public String getTitre() {
        return titre;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public Media() {
    }

    public Media(String titre, int anneePublication) {
        this.titre = titre;
        this.anneePublication = anneePublication;
    }

    @Override
    public String toString() {
        String g = titre + "( " + anneePublication + " )";
        return g;
    }

    public abstract String getDescription();



}
