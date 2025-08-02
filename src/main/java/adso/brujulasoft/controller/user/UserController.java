package adso.brujulasoft.controller.user;

import adso.brujulasoft.dtos.user.UserDTO;
import adso.brujulasoft.model.user.User;
import adso.brujulasoft.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user")
@CrossOrigin("*")
public class UserController {
  @Autowired
  private UserService userService;

  @PostMapping
  public ResponseEntity<?> createUser(@RequestBody UserDTO userDTO) {
    User savedUser = userService.saveUser(userDTO);
    return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
  }

  @PutMapping("/{userId}")
  public ResponseEntity<?> editUser(@PathVariable Long userId, @RequestBody UserDTO updateUserDTO) {
    User updatedUser = userService.editUser(userId, updateUserDTO);
    return new ResponseEntity<>(updatedUser, HttpStatus.OK);
  }

  @GetMapping("/{userId}")
  public ResponseEntity<?> getUserById(@PathVariable Long userId) {
    User user = userService.findById(userId);
    return new ResponseEntity<>(user, HttpStatus.OK);
  }

  @GetMapping
  public ResponseEntity<?> getAllUsers() {
    List<User> users = userService.findAllUsers();
    return new ResponseEntity<>(users, HttpStatus.OK);
  }

  @DeleteMapping("/{userId}")
  public ResponseEntity<?> deleteUserById(@PathVariable Long userId) {
    userService.deleteUser(userId);
    return new ResponseEntity<>("User successfully deleted", HttpStatus.OK);
  }

}
