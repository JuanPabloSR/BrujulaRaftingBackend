package adso.brujulasoft.service.user;


import adso.brujulasoft.dtos.user.UserDTO;
import adso.brujulasoft.exceptions.RequestException;
import adso.brujulasoft.model.user.User;
import adso.brujulasoft.repository.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User saveUser(UserDTO userDTO) {
        User user = createUserFromDTO(userDTO);
        return userRepository.save(user);
    }

    private User createUserFromDTO(UserDTO userDTO) {
        User user = new User();
        user.setName(userDTO.getName());
        user.setLastName(userDTO.getLastName());
        user.setEmail(userDTO.getEmail());
        user.setCourse(userDTO.getCourse());
        user.setAge(userDTO.getAge());
        return user;
    }

    // UPDATE
    @Override
    public User editUser(Long userId, UserDTO updateUserDto) {
        User userToUpdate = getUserOrThrow(userId);
        updateUserFromDTO(userToUpdate, updateUserDto);
        return userRepository.save(userToUpdate);
    }

    private void updateUserFromDTO(User userToUpdate, UserDTO updateUserDto) {
        userToUpdate.setName(updateUserDto.getName());
        userToUpdate.setLastName(updateUserDto.getLastName());
        userToUpdate.setEmail(updateUserDto.getEmail());
        userToUpdate.setCourse(updateUserDto.getCourse());
        userToUpdate.setAge(updateUserDto.getAge());
    }

    // READ
    @Override
    public User findById(Long userId) {
        return getUserOrThrow(userId);
    }

    @Override
    public List<User> findAllUsers() {
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            throw new RequestException(HttpStatus.NOT_FOUND, "No users exist");
        }
        return users;
    }

    // DELETE
    @Override
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new RequestException(HttpStatus.NOT_FOUND, "The User you wish to delete does not exist");
        }
        userRepository.deleteById(userId);
    }

    // Helper
    private User getUserOrThrow(Long userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new RequestException(HttpStatus.NOT_FOUND, "User not found"));
    }

}
