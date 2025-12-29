package soft.mangalib.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.mangalib.dto.ChapterRequestDTO;
import soft.mangalib.dto.ChapterResponseDTO;
import soft.mangalib.entities.Chapter;
import soft.mangalib.entities.Manga;
import soft.mangalib.exceptions.NotFoundException;
import soft.mangalib.mappers.ChapterMapper;
import soft.mangalib.repositories.ChapterRepository;
import soft.mangalib.repositories.MangaRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChapterService {

    private final ChapterRepository chapterRepository;
    private final MangaRepository mangaRepository;
    private final ChapterMapper chapterMapper;

    public List<ChapterResponseDTO> getByManga(Long mangaId) {
        return chapterRepository.findByMangaIdOrderByNumberAsc(mangaId).stream()
                .map(chapterMapper::toDto).toList();
    }

    public ChapterResponseDTO create(Long mangaId, ChapterRequestDTO dto) {
        Manga manga = mangaRepository.findById(mangaId).orElseThrow(() -> new NotFoundException("Manga not found"));

        Chapter chapter = Chapter.builder()
                .manga(manga)
                .number(dto.getNumber())
                .title(dto.getTitle())
                .publishedAt(LocalDateTime.now())
                .build();

        return chapterMapper.toDto(chapterRepository.save(chapter));
    }

    public ChapterResponseDTO update(Long chapterId, ChapterRequestDTO dto) {
        Chapter chapter = chapterRepository.findById(chapterId).orElseThrow(() -> new NotFoundException("Chapter not found"));
        chapter.setNumber(dto.getNumber());
        chapter.setTitle(dto.getTitle());
        return chapterMapper.toDto(chapterRepository.save(chapter));
    }

    public void delete(Long id) {
        chapterRepository.deleteById(id);
    }
}
