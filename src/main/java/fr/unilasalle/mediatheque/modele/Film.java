package fr.unilasalle.mediatheque.modele;

import jakarta.persistence.Entity;

@Entity
public class Film extends Document {

    private int dureeMinutes;

    @Override
    public int dureeMaxEmprunt() {
        return 7;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public void setDureeMinutes(int dureeMinutes) {
        this.dureeMinutes = dureeMinutes;
    }
}
