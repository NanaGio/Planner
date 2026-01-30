package complanner.planner_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
import java.time.LocalTime;

@Entity
@Data

public class Materia {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeMateria;
    private LocalTime horarioInicio;
    private LocalTime horarioFim;

    @OneToMany(mappedBy = "materia", cascade = CascadeType.ALL)
    private List<Avaliacao> avaliacoes;

}
