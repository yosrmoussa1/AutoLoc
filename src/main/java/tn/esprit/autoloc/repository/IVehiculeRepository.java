package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IVehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    Vehicule findByReservationsContratIdContrat(Long idContrat);

    @Query(value="SELECT * from vehicule v join maintenance m on (v.id_vehicule=m.vehicule_id_vehicule) where m.id_maintenance= :idMaintenance", nativeQuery = true)
    Vehicule findVehiculesByIdMaintenanceSQL(@Param("idMaintenance") Long idMaintenance);

    @Query("SELECT m.vehicule FROM Maintenance m WHERE m.idMaintenance = :idMaintenance")
    Vehicule findVehiculesByIdMaintenanceJPQL(@Param("idMaintenance") Long idMaintenance);
}