package soft.mangalib.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="favorites",
       uniqueConstraints = @UniqueConstraint(columnNames = {"user_id","manga_id"}))
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Favorite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name="user_id")
    private User user;

    @ManyToOne(optional=false)
    @JoinColumn(name="manga_id")
    private Manga manga;

    @Column(nullable=false)
    private LocalDateTime createdAt;
}
