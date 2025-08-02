package adso.brujulasoft.dtos.user;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private String name;
    private String lastName;
    private String email;
    private String course;
    private int    age;
}
