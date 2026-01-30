package complanner.planner_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data

public class Tarefa {
    
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String texto;
    

    public enum PRIORIDADE{
        @Enumerated(EnumType.STRING)
        ALTA,
        MEDIA,
        BAIXA
    }
}
