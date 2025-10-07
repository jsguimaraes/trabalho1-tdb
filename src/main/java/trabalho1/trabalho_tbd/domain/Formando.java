package trabalho1.trabalho_tbd.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@NamedQuery(
    name = "Formando.findByCursoOrTurma",
    query = "SELECT f FROM Formando f WHERE f.curso = :nomeCurso OR f.turma = :nomeTurma"
)
public class Formando {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String curso;
    private String turma;
}