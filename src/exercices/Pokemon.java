package exercices;

public class Pokemon {
    protected String nom;
    private int niveau;
    private int pointsDeVie;
    private boolean capture;
    private static int nombreCreer = 0;  // une variable static est une variable qui est partagée à tous
                                         // les objets d'une classe, n'importe quelle pokemon creer peut accéder à nombreCreer
    protected String couleur;
    public Pokemon() {
        this("MissingNo.", 1, 10);
    }

    public Pokemon(String nom) {
        this(nom, 1, 10);
        System.out.println ("ici");
        nombreCreer++;
    }

    public Pokemon(String nom, int niveau, int pointsDeVie) {
        this.nom = nom;
        this.niveau = niveau;
        this.pointsDeVie = pointsDeVie;
    }

    public Pokemon(Pokemon autre) {
        this(autre.nom, autre.niveau, autre.pointsDeVie);
    }

    public String getNom() {
        return nom;
    }

    public int getNiveau() {
        return niveau;
    }

    public int getPointsDeVie() {
        return pointsDeVie;
    }

    public boolean getCapture() {
        return capture;
    }

    public int getnombreCreer() {
        return nombreCreer;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setNiveau(int niveau) {
        if (niveau >= 1 && niveau <= 100) {
            this.niveau = niveau;
        } else {
            System.out.println("Niveau invalide : " + niveau);
        }
    }

    public void afficher() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return nom + " | niv. " + niveau + " | PV : " + pointsDeVie + " | capturé : " + capture;
    }

    public void capturer() {
        capture = true;
        System.out.println(nom + " est capturé !");
    }

    public int experience() {
        return niveau * niveau * niveau;
    }

    private boolean subirDegats(int degats) {
        pointsDeVie = pointsDeVie - degats;
        if (pointsDeVie < 0) {
            pointsDeVie = 0;
        }
        return pointsDeVie == 0;
    }

    public void attaquer(Pokemon cible) {
        System.out.println(nom + " attaque " + cible.nom + " : " + niveau + " dégâts.");
        boolean ko = cible.subirDegats(niveau);
        if (ko) {
            System.out.println(cible.nom + " est K.O. !");
        }
    }
}