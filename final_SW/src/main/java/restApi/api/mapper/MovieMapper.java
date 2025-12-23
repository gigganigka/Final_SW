package restApi.api.mapper;

import org.mapstruct.Mapper;
import restApi.api.entity.Movie;
import restApi.api.dto.MovieDto;
import java.util.List;

@Mapper(componentModel = "spring")
public interface MovieMapper {
    MovieDto toDto(Movie movie);
    Movie toEntity(MovieDto movieDto);
    List<MovieDto> toDtoList(List<Movie> movieList);
}