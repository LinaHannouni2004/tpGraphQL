package ma.emsi.linahannouni.tpgrahpql.repository;

import ma.emsi.linahannouni.tpgrahpql.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant,Long>
{
}
