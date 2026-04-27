package Entity;

public class Livre {
    private String titre;
    private double prix;

    public String GetTitre() {
        return titre;
    }

    public void setPrix(double prix) {
        if (prix >= 0) {
            this.prix = prix;
        } else {
            System.out.println("Le prix doit être positif!");
        }
    }
}