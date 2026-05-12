package veiculos;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByMarca(String marca);

    List<Veiculo> findByModelo(String modelo);

    List<Veiculo> findByAno(int ano);

    List<Veiculo> findByStatus(StatusVeiculo status);
}
