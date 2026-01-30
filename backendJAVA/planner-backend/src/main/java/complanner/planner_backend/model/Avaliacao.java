package complanner.planner_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data

public class Avaliacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private String assunto;
    private float notaValor;
    private float minhaNota;
    private LocalDate dataEntrega;

    @ManyToOne
    @JoinColumn(name = "materia_id")
    private Materia materia;
}
