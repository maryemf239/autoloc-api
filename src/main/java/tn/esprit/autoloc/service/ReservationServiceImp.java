
package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Repository.IReservationRepository;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImp implements IReservation {

    private final IReservationRepository reservationRepo;

    @Override
    public Reservation addReservation(Reservation reservation) {
        if (reservation.getIdReservation() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle réservation ne doit pas avoir d'identifiant"
            );
        }

        verifier(reservation);

        return reservationRepo.save(reservation);
    }

    @Override
    public void deleteReservation(long id) {
        if (!reservationRepo.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }

        reservationRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> retrieveReservation() {
        return reservationRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Reservation retrieveById(long id) {
        return reservationRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Reservation", id)
                );
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        if (reservation.getIdReservation() == null) {
            throw new IllegalArgumentException(
                    "L'identifiant est obligatoire pour la mise à jour"
            );
        }

        Reservation existant = retrieveById(reservation.getIdReservation());

        verifier(reservation);

        existant.setDateDebut(reservation.getDateDebut());
        existant.setDateFin(reservation.getDateFin());
        existant.setStatut(reservation.getStatut());
        existant.setClient(reservation.getClient());
        existant.setVehicule(reservation.getVehicule());
        existant.setContrat(reservation.getContrat());

        return reservationRepo.save(existant);
    }

    private void verifier(Reservation reservation) {
        if (reservation.getDateDebut() == null
                || reservation.getDateFin() == null) {
            throw new IllegalArgumentException(
                    "Les dates de début et de fin sont obligatoires"
            );
        }

        if (reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new IllegalArgumentException(
                    "La date de fin est antérieure à la date de début"
            );
        }
    }
}
