package soft.mangalib.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import soft.mangalib.entities.Manga;

import java.util.List;

public interface MangaRepository extends JpaRepository<Manga, Long> {

    @Query("select distinct m from Manga m left join m.genres g " +
           "where (:q is null or lower(m.title) like lower(concat('%', :q, '%'))) " +
           "and (:genreId is null or g.id = :genreId)")
    List<Manga> search(String q, Long genreId);
}
