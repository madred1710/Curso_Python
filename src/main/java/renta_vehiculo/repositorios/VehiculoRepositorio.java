package renta_vehiculo.repositorios;

import renta_vehiculo.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VehiculoRepositorio
        extends JpaRepository<Vehiculo, Integer> {

    List<Vehiculo> findByEstado(String estado);

}
