package soft.mangalib.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import soft.mangalib.entities.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {
    boolean existsByNameIgnoreCase(String name);
}
