package restApi.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import restApi.api.dto.MovieDto;
import restApi.api.entity.Movie;
import restApi.api.mapper.MovieMapper;
import restApi.api.repository.MovieRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public List<MovieDto> getAll() {
        return movieMapper.toDtoList(movieRepository.findAll());
    }

    public MovieDto getById(Long id) {
        return movieRepository.findById(id)
                .map(movieMapper::toDto)
                .orElse(null);
    }

    public MovieDto addMovie(MovieDto movieDto) {
        Movie movie = movieMapper.toEntity(movieDto);
        Movie savedMovie = movieRepository.save(movie);
        return movieMapper.toDto(savedMovie);
    }
    public MovieDto updateMovie(Long id, MovieDto movieDto) {
        Movie updateMovie = movieRepository.findById(id)
                .orElse(null);

        updateMovie.setTitle(movieDto.getTitle());
        updateMovie.setGenre(movieDto.getGenre());
        updateMovie.setDuration(movieDto.getDuration());
        updateMovie.setRating(movieDto.getRating());
        updateMovie.setDescription(movieDto.getDescription());

        Movie savedMovie = movieRepository.save(updateMovie);
        return movieMapper.toDto(savedMovie);
    }

    public boolean deleteMovie(Long id) {
        if (movieRepository.existsById(id)) {
            movieRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
