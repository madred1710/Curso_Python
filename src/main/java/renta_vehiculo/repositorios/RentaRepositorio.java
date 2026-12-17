package renta_vehiculo.repositorios;

import renta_vehiculo.entity.Renta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RentaRepositorio
        extends JpaRepository<Renta, Integer> {

    List<Renta> findByEstado(String estado);

    boolean existsByVehiculoIdAndEstado(Integer vehiculoId, String estado);

}

