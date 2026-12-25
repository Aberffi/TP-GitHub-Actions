package ma.roombook;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ReservationTest {

    @Test
    void deuxReservationsQuiSeChevauchent() {
        Reservation r1 = new Reservation(
                "Salle A",
                LocalDateTime.of(2026, 1, 10, 10, 0),
                LocalDateTime.of(2026, 1, 10, 12, 0)
        );

        Reservation r2 = new Reservation(
                "Salle A",
                LocalDateTime.of(2026, 1, 10, 11, 0),
                LocalDateTime.of(2026, 1, 10, 13, 0)
        );

        assertTrue(r1.chevauche(r2));
    }

    @Test
    void deuxReservationsSansChevauchement() {
        Reservation r1 = new Reservation(
                "Salle A",
                LocalDateTime.of(2026, 1, 10, 10, 0),
                LocalDateTime.of(2026, 1, 10, 12, 0)
        );

        Reservation r2 = new Reservation(
                "Salle A",
                LocalDateTime.of(2026, 1, 10, 12, 0),
                LocalDateTime.of(2026, 1, 10, 14, 0)
        );

        assertFalse(r1.chevauche(r2));
    }

    @Test
    void reservationsDansDesSallesDifferentes() {
        Reservation r1 = new Reservation(
                "Salle A",
                LocalDateTime.of(2026, 1, 10, 10, 0),
                LocalDateTime.of(2026, 1, 10, 12, 0)
        );

        Reservation r2 = new Reservation(
                "Salle B",
                LocalDateTime.of(2026, 1, 10, 11, 0),
                LocalDateTime.of(2026, 1, 10, 13, 0)
        );

        assertFalse(r1.chevauche(r2));
    }
}