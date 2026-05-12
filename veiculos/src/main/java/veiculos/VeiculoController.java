package veiculos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    @Autowired
    private VeiculoRepository repository;

    // LISTAR TODOS
    @GetMapping
    public List<Veiculo> listar() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Veiculo buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // CRIAR VEÍCULO
    @PostMapping
    public Veiculo criar(@RequestBody Veiculo veiculo) {
        return repository.save(veiculo);
    }

    // ATUALIZAR VEÍCULO
    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo novo) {
        Veiculo v = repository.findById(id).orElse(null);

        if (v != null) {
            v.setModelo(novo.getModelo());
            v.setMarca(novo.getMarca());
            v.setAno(novo.getAno());
            v.setPreco(novo.getPreco());
            v.setQuilometragem(novo.getQuilometragem());
            v.setStatus(novo.getStatus());

            return repository.save(v);
        }

        return null;
    }

    // DELETAR VEÍCULO
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // 🔍 FILTRO POR MARCA
@GetMapping("/marca/{marca}")
public List<Veiculo> buscarPorMarca(@PathVariable String marca) {
    return repository.findByMarca(marca);
}

// 🔍 FILTRO POR MODELO
@GetMapping("/modelo/{modelo}")
public List<Veiculo> buscarPorModelo(@PathVariable String modelo) {
    return repository.findByModelo(modelo);
}

// 🔍 FILTRO POR ANO
@GetMapping("/ano/{ano}")
public List<Veiculo> buscarPorAno(@PathVariable int ano) {
    return repository.findByAno(ano);
}

// 🔍 FILTRO POR STATUS
@GetMapping("/status/{status}")
public List<Veiculo> buscarPorStatus(@PathVariable StatusVeiculo status) {
    return repository.findByStatus(status);
}
}