package fr.unilasalle.mediatheque.modele;

import jakarta.persistence.Entity;

@Entity
public class Livre extends Document {

    private int nbPages;

    @Override
    public int dureeMaxEmprunt() {
        return 21;
    }

    public int getNbPages() {
        return nbPages;
    }

    public void setNbPages(int nbPages) {
        this.nbPages = nbPages;
    }
}
