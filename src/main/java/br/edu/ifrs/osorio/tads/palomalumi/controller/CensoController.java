
package br.edu.ifrs.osorio.tads.palomalumi.controller;
import br.edu.ifrs.osorio.tads.palomalumi.model.Censo;
import br.edu.ifrs.osorio.tads.palomalumi.repository.CensoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/censos")
public class CensoController {

    @Autowired
    private CensoRepository censoRepository;

    @GetMapping
    public List<Censo> getAllCensos() {
        return censoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Censo> getCensoById(@PathVariable Long id) {
        Optional<Censo> censo = censoRepository.findById(id);
        return censo.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Censo createCenso(@RequestBody Censo censo) {
        return censoRepository.save(censo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Censo> updateCenso(@PathVariable Long id, @RequestBody Censo censoDetails) {
        Optional<Censo> censo = censoRepository.findById(id);
        if (censo.isPresent()) {
            Censo existingCenso = censo.get();
            //existingCenso.setDataCenso(censoDetails.getDataCenso());
            existingCenso.setLatitude(censoDetails.getLatitude());
            existingCenso.setLongitude(censoDetails.getLongitude());
            //existingCenso.setObservador(censoDetails.getObservador());
            //existingCenso.setProjeto(censoDetails.getProjeto());
            return ResponseEntity.ok(censoRepository.save(existingCenso));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCenso(@PathVariable Long id) {
        if (censoRepository.existsById(id)) {
            censoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}