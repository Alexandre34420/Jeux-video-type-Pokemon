public class Pokemon { //classe Pokemon. Une classe est un modèle de donnée qui représente
    // une entité de notre programme (Pokemon, inventaire dans minecraft, arme dans Fortnite
    // on se sert d'une classe pour créer des objets : le langage alloue de la mémoire et
    // copie colle la classe, on la remplit (initialise les attributs avec la constructeur
    // donc ce qui nous créer un objet)
    private String nom;        //attributs
    private int pointDeVie;
    private int niveau;
    private boolean capture;

    Pokemon (String nom, int pointDeVie, int niveau, boolean capture){     //methode constructeur
        this.nom = nom;   //this fait référence à l'objet actuel,
        // il nous permet d'accéder à l'attribut de l'objet,
        // il nous permet d'accéder à l'attribut nom
        this.pointDeVie = pointDeVie;
        this.niveau = niveau;
        this.capture = capture;
    }

// un constructeur initialise les attributs de la classe, il peut y avoir plusieurs constructeurs
    // s'ils sont différents en nombre de paramètre ou en type des paramètres
    Pokemon (String nom)
    { //Surcharge, le nombre de paramètre diffère.
        this.nom = nom;
    }

    Pokemon (int pointDeVie)
    { //Surcharge, le type des paramètre diffère.
        this.pointDeVie = pointDeVie;
    }

    Pokemon (String nom, int pointDeVie)
    {
        this.nom = nom;
        this.pointDeVie = pointDeVie;
    }
    public void Capturer() { //methode capturer
        capture = true;
        System.out.println("le pokemon " + nom + " a été capturé");
    }
    public int getPointDeVie () {
        return pointDeVie;
    }

    public String getNom () {
        return nom;
    }  //un getter permet de lire une variable private en dehors de la classe

    public int getNiveau () {
        return niveau;
    }

    public boolean getCapture () {
        return capture;
    }

    public void setNom (String nom) {  //un setter permet de modifier une variable private
                                        // en dehors de la classe
        this.nom = nom;
    }

    public void setNiveau (int niveau) {
        if (niveau >= 1 && niveau <= 10) {
            this.niveau = niveau;
        } else {
            System.out.println ("Niveau invalide");
        }
    }
    public void infligerDegat (int degats){ //methode infligerDegat
        if (degats <= 0) {
            System.out.println ("Les dégats infligées doivent être supérieur à 0");
            return;
        }
        if (pointDeVie - degats <= 0) {  //Verifie que l'utilisateur diminue
            // pas les points de vie en dessous de 0
            pointDeVie = 0;
        } else {
            pointDeVie -= degats;
        }

        pointDeVie -= degats;

        System.out.println ("Le pokemon " + nom + " a subi " + degats + " degats");
    }

    public void ajouterPointdeVie (int regeneration){ //Encapsulation de la variable PointDeVie
        // Grâce à l'encapsulation on s'assure que l'utilisateur ne fait pas n'importe quoi avec
        // la variable point de vie
        if (regeneration <= 0) { // Verifie que l'utilisateur ne diminue pas les points de vie
            System.out.println ("Les points de vie ajoutées doivent être supérieur à 0");
            return;
        }
        if (pointDeVie + regeneration >= 100) {  //Verifie que l'utilisateur augmente
            // pas les points de vie au dessus de 100
            pointDeVie = 100;
        } else {
            pointDeVie += regeneration;
        }

        System.out.println ("Le pokemon " + nom + " a regenere de " + regeneration + "point de vie");
    }
}
