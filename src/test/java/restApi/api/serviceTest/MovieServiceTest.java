package restApi.api.serviceTest;

import jakarta.transaction.Transactional;
import restApi.api.service.MovieService;
import restApi.api.dto.MovieDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@Transactional
@SpringBootTest
public class MovieServiceTest {
        @Autowired
        private MovieService movieService;

        @Test
        void getAllTest(){

            List<MovieDto> movieDtos = movieService.getAll();

            Assertions.assertNotNull(movieDtos);

            Assertions.assertNotEquals(0, movieDtos.size());

            for (int i = 0; i < movieDtos.size(); i++) {

                MovieDto movieDto = movieDtos.get(i);

                Assertions.assertNotNull(movieDto.getId());
                Assertions.assertNotNull(movieDto.getTitle());
                Assertions.assertNotNull(movieDto.getGenre());
                Assertions.assertNotNull(movieDto.getDuration());
                Assertions.assertNotNull(movieDto.getRating());
                Assertions.assertNotNull(movieDto.getDescription());
            }

        }
        @Test
        void getByIdTest(){

            Random random = new Random();

            System.out.println(movieService.getAll().size());

            int randomIndex = random.nextInt(movieService.getAll().size());

            Long someIndex = movieService.getAll().get(randomIndex).getId();

            MovieDto userDto = movieService.getById(someIndex);

            Assertions.assertNotNull(userDto);

            Assertions.assertNotNull(userDto.getId());
            Assertions.assertNotNull(userDto.getTitle());
            Assertions.assertNotNull(userDto.getGenre());
            Assertions.assertNotNull(userDto.getDuration());
            Assertions.assertNotNull(userDto.getRating());
            Assertions.assertNotNull(userDto.getDescription());

            MovieDto dto = movieService.getById(-1L);
            Assertions.assertNull(dto);
        }

        @Test
        void addTest(){

            MovieDto movie = new MovieDto();
            movie.setTitle("Avatar");
            movie.setGenre("fantasy");
            movie.setDuration(130);
            movie.setRating(5);
            movie.setDescription("Aliens");

            MovieDto createdMovie = movieService.addMovie(movie);

            Assertions.assertNotNull(createdMovie);

            Assertions.assertNotNull(createdMovie.getId());
            Assertions.assertNotNull(createdMovie.getTitle());
            Assertions.assertNotNull(createdMovie.getGenre());
            Assertions.assertNotNull(createdMovie.getDuration());
            Assertions.assertNotNull(createdMovie.getRating());
            Assertions.assertNotNull(createdMovie.getDescription());

            Assertions.assertEquals(movie.getTitle(), createdMovie.getTitle());
            Assertions.assertEquals(movie.getGenre(), createdMovie.getGenre());

            MovieDto dto = movieService.getById(createdMovie.getId());

            Assertions.assertNotNull(dto);

            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getTitle());
            Assertions.assertNotNull(dto.getGenre());
            Assertions.assertNotNull(dto.getDuration());
            Assertions.assertNotNull(dto.getRating());
            Assertions.assertNotNull(dto.getDescription());

            Assertions.assertEquals(createdMovie.getId(), dto.getId());
            Assertions.assertEquals(createdMovie.getTitle(), dto.getTitle());
            Assertions.assertEquals(createdMovie.getGenre(), dto.getGenre());
            Assertions.assertEquals(createdMovie.getDuration(), dto.getDuration());
            Assertions.assertEquals(createdMovie.getRating(), dto.getRating());
            Assertions.assertEquals(createdMovie.getDescription(), dto.getDescription());
        }

        @Test
        void updateTest(){

            Random random = new Random();

            int randomIndex = random.nextInt(movieService.getAll().size());

            Long someIndex = movieService.getAll().get(randomIndex).getId();

            MovieDto movie = MovieDto
                    .builder()
                    .id(someIndex)
                    .title("Avatar")
                    .genre("fantasy")
                    .duration(130)
                    .rating(5)
                    .description("Aliens")
                    .build();



            MovieDto updated = movieService.updateMovie(movie.getId(), movie);

            Assertions.assertNotNull(updated);

            Assertions.assertNotNull(updated.getId());
            Assertions.assertNotNull(updated.getTitle());
            Assertions.assertNotNull(updated.getGenre());
            Assertions.assertNotNull(updated.getDuration());
            Assertions.assertNotNull(updated.getRating());
            Assertions.assertNotNull(updated.getDescription());

            MovieDto changedMovie = movieService.getById(movie.getId());

            Assertions.assertNotNull(changedMovie);

            Assertions.assertNotNull(changedMovie.getId());
            Assertions.assertNotNull(changedMovie.getTitle());
            Assertions.assertNotNull(changedMovie.getGenre());
            Assertions.assertNotNull(changedMovie.getDuration());
            Assertions.assertNotNull(changedMovie.getRating());
            Assertions.assertNotNull(changedMovie.getDescription());

            Assertions.assertEquals(updated.getId(), changedMovie.getId());
            Assertions.assertEquals(updated.getTitle(), changedMovie.getTitle());
            Assertions.assertEquals(updated.getDuration(), changedMovie.getDuration());
            Assertions.assertEquals(updated.getRating(), changedMovie.getRating());
            Assertions.assertEquals(updated.getDescription(), changedMovie.getDescription());
        }

        @Test
        void deleteTest(){

            Random random = new Random();

            int randomIndex = random.nextInt(movieService.getAll().size());

            Long someIndex = movieService.getAll().get(randomIndex).getId();
            Assertions.assertTrue(movieService.deleteMovie(someIndex));

            MovieDto movieDto = movieService.getById(someIndex);

            Assertions.assertNull(movieDto);

        }

    }