package Restapi.api.serviceTest;

import jakarta.transaction.Transactional;
import restApi.api.service.UserService;
import restApi.api.dto.UserDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@Transactional
@SpringBootTest
public class UserServiceTest {
        @Autowired
        private UserService userService;

        @Test
        void getAllTest(){

            List<UserDto> userDtos = userService.getAll();

            Assertions.assertNotNull(userDtos);

            Assertions.assertNotEquals(0, userDtos.size());

            for (int i = 0; i < userDtos.size(); i++) {

                UserDto itemDto = userDtos.get(i);

                Assertions.assertNotNull(itemDto.getId());
                Assertions.assertNotNull(itemDto.getEmail());
                Assertions.assertNotNull(itemDto.getPassword());
                Assertions.assertNotNull(itemDto.getRole());
            }

        }
        @Test
        void getByIdTest(){

            Random random = new Random();

            System.out.println(userService.getAll().size());

            int randomIndex = random.nextInt(userService.getAll().size());

            Long someIndex = userService.getAll().get(randomIndex).getId();

            UserDto userDto = userService.getById(someIndex);

            Assertions.assertNotNull(userDto);

            Assertions.assertNotNull(userDto.getId());
            Assertions.assertNotNull(userDto.getEmail());
            Assertions.assertNotNull(userDto.getPassword());
            Assertions.assertNotNull(userDto.getRole());

            UserDto dto = userService.getById(-1L);
            Assertions.assertNull(dto);
        }

        @Test
        void addTest(){

            UserDto user = new UserDto();
            user.setEmail("Asem");
            user.setPassword("asemok");
            user.setRole("USER");

            UserDto createdUser = userService.addUser(user);

            Assertions.assertNotNull(createdUser);

            Assertions.assertNotNull(createdUser.getId());
            Assertions.assertNotNull(createdUser.getEmail());
            Assertions.assertNotNull(createdUser.getPassword());
            Assertions.assertNotNull(createdUser.getRole());

            Assertions.assertEquals(user.getEmail(), createdUser.getEmail());
            Assertions.assertEquals(user.getPassword(), createdUser.getPassword());
            Assertions.assertEquals(user.getRole(), createdUser.getRole());

            UserDto dto = userService.getById(createdUser.getId());

            Assertions.assertNotNull(dto);

            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getEmail());
            Assertions.assertNotNull(dto.getPassword());
            Assertions.assertNotNull(dto.getRole());

            Assertions.assertEquals(createdUser.getId(), dto.getId());
            Assertions.assertEquals(createdUser.getEmail(), dto.getEmail());
            Assertions.assertEquals(createdUser.getPassword(), dto.getPassword());
            Assertions.assertEquals(createdUser.getRole(), dto.getRole());
        }

        @Test
        void updateTest(){

            Random random = new Random();

            int randomIndex = random.nextInt(userService.getAll().size());

            Long someIndex = userService.getAll().get(randomIndex).getId();

            UserDto user = UserDto
                    .builder()
                    .id(someIndex)
                    .email("asem@gmail.com")
                    .password("asemok")
                    .role("USER")
                    .build();



            UserDto updated = userService.updateUser(user.getId(), user);

            Assertions.assertNotNull(updated);

            Assertions.assertNotNull(updated.getId());
            Assertions.assertNotNull(updated.getEmail());
            Assertions.assertNotNull(updated.getPassword());
            Assertions.assertNotNull(updated.getRole());

            UserDto changedUser = userService.getById(user.getId());

            Assertions.assertNotNull(changedUser);

            Assertions.assertNotNull(changedUser.getId());
            Assertions.assertNotNull(changedUser.getEmail());
            Assertions.assertNotNull(changedUser.getPassword());
            Assertions.assertNotNull(changedUser.getRole());

            Assertions.assertEquals(updated.getId(), changedUser.getId());
            Assertions.assertEquals(updated.getEmail(), changedUser.getEmail());
            Assertions.assertEquals(updated.getPassword(), changedUser.getPassword());
            Assertions.assertEquals(updated.getRole(), changedUser.getRole());
        }

        @Test
        void deleteTest(){

            Random random = new Random();

            int randomIndex = random.nextInt(userService.getAll().size());

            Long someIndex = userService.getAll().get(randomIndex).getId();
            Assertions.assertTrue(userService.deleteUser(someIndex));

            UserDto userDto = userService.getById(someIndex);

            Assertions.assertNull(userDto);

        }

    }