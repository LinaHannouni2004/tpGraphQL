package ma.emsi.linahannouni.tpgrahpql.services;

import ma.emsi.linahannouni.tpgrahpql.dto.DtoToEtudiant;
import ma.emsi.linahannouni.tpgrahpql.dto.EtudiantDTO;
import ma.emsi.linahannouni.tpgrahpql.entity.Etudiant;
import ma.emsi.linahannouni.tpgrahpql.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CentreService {

    @Autowired
    private CentreRepository centreRepository;

    public List<Centre> centres() {
        return centreRepository.findAll();
    }

    public Centre getCentre(long id) {
        return centreRepository.findById(id).orElse(null);
    }


    public Centre addCentre(Centre centre) {
        return centreRepository.save(centre);
    }

    public Centre updateCentre(Long id, Centre centre) {
        return centreRepository.findById(id)
                .map(c -> {
                    c.setNom(centre.getNom());
                    c.setAdresse(centre.getAdresse());
                    return centreRepository.save(c);
                })
                .orElse(null);
    }

    public String deleteCentre(Long id) {
        if (centreRepository.findById(id).isPresent()) {
            centreRepository.deleteById(id);
            return String.format("Le centre %s est bien supprimé !", id);
        }
        return String.format("Le centre %s n'existe pas !", id);
    }
}