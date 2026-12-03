# Exercice — `@Override` et la signature

**Cours** : CM2 p. 22, 24-26
**Fichiers** : `Pokemon.java`, `Main.java`
**Point de départ** : ton projet `Pokemon` à la fin de l'exercice sur `toString()`. Si tu ne l'as plus,
recopie le code de l'annexe, à la fin de ce fichier.

## Objectif

Comprendre ce que vérifie `@Override`, en provoquant une à une les erreurs qu'il détecte.

## Avant de commencer

- Écris tes réponses dans `Reponses.txt`, sous le titre « CM2 — @Override ».
- Avant chaque lancement, note ce que tu penses voir s'afficher.
- Les exercices 2 à 6 modifient volontairement `toString()` : à la fin de chacun, **remets la méthode
  exactement comme avant**.

---

## Exercice 1 — Lire une signature

Dans `Reponses.txt`, découpe ces deux déclarations en quatre parties : la visibilité, le type de retour, le
nom et les paramètres.

```java
public String toString()
public void attaquer(Pokemon cible)
```

## Exercice 2 — Une faute de frappe avec `@Override` (p. 26)

1. Renomme ta méthode `tostring()`, avec un `s` minuscule. Garde `@Override` au-dessus.
2. Lance. Ce code ne doit **pas** compiler, c'est voulu. Recopie le message d'erreur dans `Reponses.txt`.

## Exercice 3 — La même faute sans `@Override`

1. Garde le nom `tostring()`, et supprime la ligne `@Override`.
2. Remplace le contenu du `main` par le code ci-dessous, puis lance. Le résultat est faux, c'est voulu :
   note-le dans `Reponses.txt`.

```java
Pokemon pikachu = new Pokemon("Pikachu", 25, 55);
System.out.println(pikachu);
pikachu.afficher();
```

3. Remets le nom `toString()` et la ligne `@Override`.

## Exercice 4 — La visibilité

1. Supprime le mot `public` devant `toString()`.
2. Lance. Ce code ne doit **pas** compiler, c'est voulu. Recopie les deux lignes du message dans
   `Reponses.txt`, puis remets `public`.

## Exercice 5 — Le type de retour

1. Remplace `String` par `void` dans la déclaration : `public void toString()`.
2. Lance. Ce code ne doit **pas** compiler, c'est voulu. Le compilateur affiche plusieurs erreurs : recopie
   la première, avec sa deuxième ligne, puis remets `String`.

## Exercice 6 — Les paramètres

1. Ajoute un paramètre : `public String toString(int x)`.
2. Lance. Ce code ne doit **pas** compiler, c'est voulu. Recopie le message d'erreur, puis retire le
   paramètre.

## Exercice 7 — Vérifier que tout est revenu

Lance le `main` de l'exercice 3, avec ta méthode `toString()` remise comme au départ.

**Résultat attendu**

```
Pikachu | niv. 25 | PV : 55 | capturé : false
Pikachu | niv. 25 | PV : 55 | capturé : false
```

---

## Questions

Réponds par écrit dans `Reponses.txt`.

1. Que veut dire « redéfinir » une méthode ? De quelle classe vient la méthode `toString()` que tu
   redéfinis ? (p. 22, 24)
2. Que vérifie le compilateur quand il voit `@Override` ? Où place-t-on `@Override` ?
3. Comparé à l'exercice 2, pourquoi l'exercice 3 est-il plus dangereux ?
4. Pourquoi, à l'exercice 3, `afficher()` affichait-elle elle aussi `Pokemon@...` ?
5. D'après les exercices 4 à 6, quelles parties de la déclaration doivent être identiques à celle de la
   méthode d'origine ?
6. Peut-on écrire `@Override` au-dessus de `attaquer` ? Pourquoi ?

---

## Annexe — Code de départ

À n'utiliser que si tu n'as plus ton projet de la fin de l'exercice sur `toString()`. `Pokemon.java` :

```java
public class Pokemon {
    private String nom;
    private int niveau;
    private int pointsDeVie;
    private boolean capture;

    public Pokemon() {
        this("MissingNo.", 1, 10);
    }

    public Pokemon(String nom) {
        this(nom, 1, 10);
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
```
