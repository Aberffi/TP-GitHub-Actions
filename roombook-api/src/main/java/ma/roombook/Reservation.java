package ma.roombook;

import java.time.LocalDateTime;

public class Reservation {

    private String salle;
    private LocalDateTime debut;
    private LocalDateTime fin;

    public Reservation(String salle, LocalDateTime debut, LocalDateTime fin) {
        this.salle = salle;
        this.debut = debut;
        this.fin = fin;
    }

    public boolean chevauche(Reservation autre) {
        return salle.equals(autre.salle)
                && debut.isBefore(autre.fin)
                && autre.debut.isBefore(fin);
    }
}