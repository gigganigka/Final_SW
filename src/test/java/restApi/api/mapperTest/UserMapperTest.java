package restApi.api.mapperTest;

import restApi.api.dto.UserDto;
import restApi.api.entity.User;
import restApi.api.mapper.UserMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class UserMapperTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    void convertEntityToDtoTest() {
        User entityUser = new User(1L, "asem@gmail.com", "asemok", "USER");

        UserDto dtoUser = userMapper.toDto(entityUser);

        Assertions.assertNotNull(dtoUser);
        Assertions.assertNotNull(dtoUser.getId());
        Assertions.assertNotNull(dtoUser.getEmail());
        Assertions.assertNotNull(dtoUser.getPassword());
        Assertions.assertNotNull(dtoUser.getRole());

        Assertions.assertEquals(entityUser.getId(), dtoUser.getId());
        Assertions.assertEquals(entityUser.getEmail(), dtoUser.getEmail());
        Assertions.assertEquals(entityUser.getPassword(), dtoUser.getPassword());
        Assertions.assertEquals(entityUser.getRole(), dtoUser.getRole());
    }

    @Test
    void convertDtoToEntityTest() {
        UserDto dtoUser = UserDto
                .builder()
                .id(1L)
                .email("asem@gmail.com")
                .password("pass1")
                .role("USER")
                .build();

        User entityUser = userMapper.toEntity(dtoUser);

        Assertions.assertNotNull(entityUser);
        Assertions.assertNotNull(entityUser.getId());
        Assertions.assertNotNull(entityUser.getEmail());
        Assertions.assertNotNull(entityUser.getPassword());
        Assertions.assertNotNull(entityUser.getRole());

        Assertions.assertEquals(dtoUser.getId(), entityUser.getId());
        Assertions.assertEquals(dtoUser.getEmail(), entityUser.getEmail());
        Assertions.assertEquals(dtoUser.getPassword(), entityUser.getPassword());
        Assertions.assertEquals(dtoUser.getRole(), entityUser.getRole());
    }

    @Test
    void convertEntityListToDtoList() {
        List<User> entityList = new ArrayList<>();
        entityList.add(new User(1L, "asem@gmail.com", "pass1", "USER"));
        entityList.add(new User(2L, "user2@gmail.com", "pass2", "ADMIN"));
        entityList.add(new User(3L, "user3@gmail.com", "pass3", "USER"));

        List<UserDto> dtoList = userMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertNotEquals(0, dtoList.size());
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            User entityUser = entityList.get(i);
            UserDto dtoUser = userMapper.toDto(entityUser);

            Assertions.assertNotNull(dtoUser);
            Assertions.assertNotNull(dtoUser.getId());
            Assertions.assertNotNull(dtoUser.getEmail());
            Assertions.assertNotNull(dtoUser.getPassword());
            Assertions.assertNotNull(dtoUser.getRole());

            Assertions.assertEquals(entityUser.getId(), dtoUser.getId());
            Assertions.assertEquals(entityUser.getEmail(), dtoUser.getEmail());
            Assertions.assertEquals(entityUser.getPassword(), dtoUser.getPassword());
            Assertions.assertEquals(entityUser.getRole(), dtoUser.getRole());
        }
    }
}
