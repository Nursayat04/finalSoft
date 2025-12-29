    package soft.mangalib.services;

    import lombok.RequiredArgsConstructor;
    import org.springframework.stereotype.Service;
    import soft.mangalib.dto.MangaRequestDTO;
    import soft.mangalib.dto.MangaResponseDTO;
    import soft.mangalib.dto.RatingStatsDTO;
    import soft.mangalib.entities.Genre;
    import soft.mangalib.entities.Manga;
    import soft.mangalib.exceptions.NotFoundException;
    import soft.mangalib.mappers.GenreMapper;
    import soft.mangalib.repositories.GenreRepository;
    import soft.mangalib.repositories.MangaRepository;
    import soft.mangalib.repositories.RatingRepository;

    import java.time.LocalDateTime;
    import java.util.List;

    @Service
    @RequiredArgsConstructor
    public class MangaService {

        private final MangaRepository mangaRepository;
        private final GenreRepository genreRepository;
        private final GenreMapper genreMapper;
        private final RatingRepository ratingRepository;

        public List<MangaResponseDTO> search(String query, Long genreId) {
            return mangaRepository.search(query, genreId).stream().map(this::toDtoWithStats).toList();
        }
        public List<MangaResponseDTO> getAll() {
            return mangaRepository.findAll()
                    .stream()
                    .map(this::toDtoWithStats)
                    .toList();
        }


        public MangaResponseDTO getById(Long id) {
            Manga manga = mangaRepository.findById(id).orElseThrow(() -> new NotFoundException("Manga not found"));
            return toDtoWithStats(manga);
        }

        public MangaResponseDTO create(MangaRequestDTO dto) {
            Manga manga = Manga.builder()
                    .title(dto.getTitle())
                    .description(dto.getDescription())
                    .status(dto.getStatus())
                    .createdAt(LocalDateTime.now())
                    .build();

            if (dto.getGenreIds() != null && !dto.getGenreIds().isEmpty()) {
                List<Genre> genres = genreRepository.findAllById(dto.getGenreIds());
                manga.setGenres(genres);
            }

            return toDtoWithStats(mangaRepository.save(manga));
        }

        public MangaResponseDTO update(Long id, MangaRequestDTO dto) {
            Manga manga = mangaRepository.findById(id).orElseThrow(() -> new NotFoundException("Manga not found"));
            manga.setTitle(dto.getTitle());
            manga.setDescription(dto.getDescription());
            manga.setStatus(dto.getStatus());

            if (dto.getGenreIds() != null) {
                List<Genre> genres = genreRepository.findAllById(dto.getGenreIds());
                manga.setGenres(genres);
            }
            return toDtoWithStats(mangaRepository.save(manga));
        }

        public void delete(Long id) {
            mangaRepository.deleteById(id);
        }

        public RatingStatsDTO ratingStats(Long mangaId) {
            return new RatingStatsDTO(ratingRepository.avgByManga(mangaId), ratingRepository.countByManga(mangaId));
        }

        private MangaResponseDTO toDtoWithStats(Manga m) {
            MangaResponseDTO dto = new MangaResponseDTO();
            dto.setId(m.getId());
            dto.setTitle(m.getTitle());
            dto.setDescription(m.getDescription());
            dto.setStatus(m.getStatus());
            dto.setCreatedAt(m.getCreatedAt());
            dto.setGenres(m.getGenres() == null ? List.of() : m.getGenres().stream().map(genreMapper::toDto).toList());

            dto.setAvgRating(ratingRepository.avgByManga(m.getId()));
            dto.setRatingCount(ratingRepository.countByManga(m.getId()));
            return dto;
        }
    }
