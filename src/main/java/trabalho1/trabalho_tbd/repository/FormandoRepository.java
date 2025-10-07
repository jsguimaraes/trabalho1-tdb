package trabalho1.trabalho_tbd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import trabalho1.trabalho_tbd.domain.Formando;

public interface FormandoRepository extends JpaRepository<Formando, Long> {

    // NamedQuery para buscar formandos por curso ou turma
    List<Formando> findByCursoOrTurma(@Param("nomeCurso") String nomeCurso, @Param("nomeTurma") String nomeTurma);

    // Consulta com agregação (contagem de formandos por curso)
    @Query("SELECT f.curso, COUNT(f) FROM Formando f GROUP BY f.curso")
    List<Object[]> countFormandosPorCurso();
}