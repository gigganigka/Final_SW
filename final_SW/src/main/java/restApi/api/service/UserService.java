package restApi.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import restApi.api.repository.UserRepository;
import restApi.api.mapper.UserMapper;
import restApi.api.dto.UserDto;
import restApi.api.entity.User;


import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserDto> getAll() {
        return userMapper.toDtoList(userRepository.findAll());
    }

    public UserDto getById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toDto)
                .orElse(null);
    }

    public void addUser(UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        User savedUser = userRepository.save(user);
        userRepository.save(savedUser);
    }

    public void updateUser(Long id, UserDto userDto) {
        User updateUser = userRepository.findById(id)
                .orElse(null);

        updateUser.setEmail(userDto.getDtoEmail());
        updateUser.setPassword(userDto.getPassword());
        updateUser.setRole(userDto.getRole());

        userRepository.save(updateUser);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
