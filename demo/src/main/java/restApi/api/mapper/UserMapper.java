package restApi.api.mapper;

import org.mapstruct.Mapper;
import restApi.api.dto.UserDto;
import restApi.api.entity.User;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserDto userDto);
    List<UserDto> toDtoList(List<User> userList);
}