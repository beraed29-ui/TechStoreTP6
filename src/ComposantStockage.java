package techstore;

public class ComposantStockage extends Article implements Garantissable {
    private int capacite;

    public ComposantStockage(String nom, double prix, int capacite) {
        super(nom, prix);
        this.capacite = capacite;
    }

    @Override
    public int garantirAppareil() {
        return capacite <= 500 ? 1 : 2;
    }

    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }

    @Override
    public String toString() {
        return super.toString() + ", capacite=" + capacite;
    }
}
