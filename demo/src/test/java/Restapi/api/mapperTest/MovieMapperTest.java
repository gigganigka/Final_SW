package Restapi.api.mapperTest;

import restApi.api.dto.MovieDto;
import restApi.api.entity.Movie;
import restApi.api.mapper.MovieMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class MovieMapperTest {
    @Autowired
    private MovieMapper movieMapper;

    @Test
    void convertEntityToDtoTest() {
        Movie entityMovie = new Movie(1L, "Avatar", "fantasy", 130, 5, "Aliens");

        MovieDto dtoMovie = movieMapper.toDto(entityMovie);

        Assertions.assertNotNull(dtoMovie);
        Assertions.assertNotNull(dtoMovie.getId());
        Assertions.assertNotNull(dtoMovie.getTitle());
        Assertions.assertNotNull(dtoMovie.getGenre());
        Assertions.assertNotNull(dtoMovie.getDuration());
        Assertions.assertNotNull(dtoMovie.getRating());
        Assertions.assertNotNull(dtoMovie.getDescription());

        Assertions.assertEquals(entityMovie.getId(), dtoMovie.getId());
        Assertions.assertEquals(entityMovie.getTitle(), dtoMovie.getTitle());
        Assertions.assertEquals(entityMovie.getGenre(), dtoMovie.getGenre());
        Assertions.assertEquals(entityMovie.getDuration(), dtoMovie.getDuration());
        Assertions.assertEquals(entityMovie.getRating(), dtoMovie.getRating());
        Assertions.assertEquals(entityMovie.getDescription(), dtoMovie.getDescription());
    }

    @Test
    void convertDtoToEntityTest() {
        MovieDto dtoMovie = MovieDto
                .builder()
                .id(1L)
                .title("Avatar")
                .genre("fantasy")
                .duration(130)
                .rating(5)
                .description("Aliens")
                .build();

        Movie entityMovie = movieMapper.toEntity(dtoMovie);

        Assertions.assertNotNull(entityMovie);
        Assertions.assertNotNull(entityMovie.getId());
        Assertions.assertNotNull(entityMovie.getTitle());
        Assertions.assertNotNull(entityMovie.getGenre());
        Assertions.assertNotNull(entityMovie.getDuration());
        Assertions.assertNotNull(entityMovie.getRating());
        Assertions.assertNotNull(entityMovie.getDescription());

        Assertions.assertEquals(dtoMovie.getId(), entityMovie.getId());
        Assertions.assertEquals(dtoMovie.getTitle(), entityMovie.getTitle());
        Assertions.assertEquals(dtoMovie.getGenre(), entityMovie.getGenre());
        Assertions.assertEquals(dtoMovie.getDuration(), entityMovie.getDuration());
        Assertions.assertEquals(dtoMovie.getRating(), entityMovie.getRating());
        Assertions.assertEquals(dtoMovie.getDescription(), entityMovie.getDescription());
    }

    @Test
    void convertEntityListToDtoList() {
        List<Movie> entityList = new ArrayList<>();

        entityList.add(new Movie(1L, "Avatar", "fantasy", 130, 5, "Aliens"));
        entityList.add(new Movie(1L, "Avatar2", "fantasy", 230, 6, "Aliens"));
        entityList.add(new Movie(1L, "Avatar3", "fantasy", 330, 7, "Aliens"));
        List<MovieDto> dtoList = movieMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertNotEquals(0, dtoList.size());
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            Movie entityMovie = entityList.get(i);
            MovieDto dtoMovie = movieMapper.toDto(entityMovie);

            Assertions.assertNotNull(dtoMovie);
            Assertions.assertNotNull(dtoMovie.getId());
            Assertions.assertNotNull(dtoMovie.getTitle());
            Assertions.assertNotNull(dtoMovie.getGenre());
            Assertions.assertNotNull(dtoMovie.getDuration());
            Assertions.assertNotNull(dtoMovie.getRating());
            Assertions.assertNotNull(dtoMovie.getDescription());

            Assertions.assertEquals(entityMovie.getId(), dtoMovie.getId());
            Assertions.assertEquals(entityMovie.getTitle(), dtoMovie.getTitle());
            Assertions.assertEquals(entityMovie.getGenre(), dtoMovie.getGenre());
            Assertions.assertEquals(entityMovie.getDuration(), dtoMovie.getDuration());
            Assertions.assertEquals(entityMovie.getRating(), dtoMovie.getRating());
            Assertions.assertEquals(entityMovie.getDescription(), dtoMovie.getDescription());
        }
    }
}

