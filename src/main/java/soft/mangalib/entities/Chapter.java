package soft.mangalib.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "chapters")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Chapter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name = "manga_id")
    private Manga manga;

    @Column(nullable=false)
    private int number;

    @Column(nullable=false)
    private String title;

    private LocalDateTime publishedAt;
}
