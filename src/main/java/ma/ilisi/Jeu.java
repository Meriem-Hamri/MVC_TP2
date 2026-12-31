package ma.ilisi;
import java.io.Serializable;

// Modèle : le JavaBean qui contient les données et les règles du jeu
public class Jeu implements Serializable {

    private int nombreMystere;
    private int tentatives;
    private String message;

    public Jeu() {
        // Math.random() donne un nombre entre 0 et 1 (1 exclu)
        nombreMystere = (int) (Math.random() * 100) + 1;
        tentatives = 0;
        message = "";
    }

    // Compare le nombre saisi au nombre mystérieux
    // Retourne true si le joueur a trouvé
    public boolean jouer(int nombre) {
        tentatives++;
        if (nombre == nombreMystere) {
            return true;
        }
        if (nombre < nombreMystere) {
            message = "Le nombre que vous avez saisi est plus petit que le nombre recherché";
        } else {
            message = "Le nombre que vous avez saisi est plus grand que le nombre recherché";
        }
        return false;
    }

    public int getNombreMystere() {
        return nombreMystere;
    }

    public void setNombreMystere(int nombreMystere) {
        this.nombreMystere = nombreMystere;
    }

    public int getTentatives() {
        return tentatives;
    }

    public void setTentatives(int tentatives) {
        this.tentatives = tentatives;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
