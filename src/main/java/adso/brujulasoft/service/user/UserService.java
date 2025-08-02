package adso.brujulasoft.service.user;



import adso.brujulasoft.dtos.user.UserDTO;
import adso.brujulasoft.model.user.User;

import java.util.List;

public interface UserService {

    User saveUser(UserDTO userDTO);

    User findById(Long userId);

    User editUser(Long userId, UserDTO updateUserDto);

    List<User> findAllUsers();

    void deleteUser(Long userId);
}
