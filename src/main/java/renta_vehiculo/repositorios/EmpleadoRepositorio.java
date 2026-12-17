package renta_vehiculo.repositorios;

import renta_vehiculo.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EmpleadoRepositorio
        extends JpaRepository<Empleado, Integer> {

    Optional<Empleado> findByUsername(String username);

}
