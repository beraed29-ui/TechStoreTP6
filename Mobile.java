package techstore;

public class Mobile extends AppareilInformatique {
    private double appareilPhotoArriere;
    private double appareilPhotoFrontal;
    private int nbSim;
    private long capaciteBatterie;

    public Mobile(String nom, double prix, double resolutionEcran, String processeur,
                  long ram, SystemeExploitation systemeExploitation,
                  double appareilPhotoArriere, double appareilPhotoFrontal,
                  int nbSim, long capaciteBatterie) {
        super(nom, prix, resolutionEcran, processeur, ram, systemeExploitation);
        this.appareilPhotoArriere = appareilPhotoArriere;
        this.appareilPhotoFrontal = appareilPhotoFrontal;
        this.nbSim = nbSim;
        this.capaciteBatterie = capaciteBatterie;
    }

    @Override
    public int garantirAppareil() {
        return getPrix() > 1000 ? 2 : 1;
    }

    public double getAppareilPhotoArriere() { return appareilPhotoArriere; }
    public void setAppareilPhotoArriere(double v) { this.appareilPhotoArriere = v; }
    public double getAppareilPhotoFrontal() { return appareilPhotoFrontal; }
    public void setAppareilPhotoFrontal(double v) { this.appareilPhotoFrontal = v; }
    public int getNbSim() { return nbSim; }
    public void setNbSim(int nbSim) { this.nbSim = nbSim; }
    public long getCapaciteBatterie() { return capaciteBatterie; }
    public void setCapaciteBatterie(long capaciteBatterie) { this.capaciteBatterie = capaciteBatterie; }

    @Override
    public String toString() {
        return super.toString() + ", appareilPhotoArriere=" + appareilPhotoArriere
                + ", appareilPhotoFrontal=" + appareilPhotoFrontal
                + ", nbSim=" + nbSim + ", capaciteBatterie=" + capaciteBatterie;
    }
}
