package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import java.util.List;

public interface IReservation {

    Reservation addReservation(Reservation reservation);

    void deleteReservation(long id);

    List<Reservation> retrieveReservation();

    Reservation retrieveById(long id);

    Reservation updateReservation(Reservation reservation);
}