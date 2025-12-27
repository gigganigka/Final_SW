package restApi.api.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import restApi.api.dto.MovieDto;
import restApi.api.entity.Movie;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-27T13:49:52+0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class MovieMapperImpl implements MovieMapper {

    @Override
    public MovieDto toDto(Movie movie) {
        if ( movie == null ) {
            return null;
        }

        MovieDto.MovieDtoBuilder movieDto = MovieDto.builder();

        movieDto.id( movie.getId() );
        movieDto.title( movie.getTitle() );
        movieDto.genre( movie.getGenre() );
        movieDto.duration( movie.getDuration() );
        movieDto.rating( movie.getRating() );
        movieDto.description( movie.getDescription() );

        return movieDto.build();
    }

    @Override
    public Movie toEntity(MovieDto movieDto) {
        if ( movieDto == null ) {
            return null;
        }

        Movie movie = new Movie();

        movie.setId( movieDto.getId() );
        movie.setTitle( movieDto.getTitle() );
        movie.setGenre( movieDto.getGenre() );
        movie.setDuration( movieDto.getDuration() );
        movie.setRating( movieDto.getRating() );
        movie.setDescription( movieDto.getDescription() );

        return movie;
    }

    @Override
    public List<MovieDto> toDtoList(List<Movie> movieList) {
        if ( movieList == null ) {
            return null;
        }

        List<MovieDto> list = new ArrayList<MovieDto>( movieList.size() );
        for ( Movie movie : movieList ) {
            list.add( toDto( movie ) );
        }

        return list;
    }
}
