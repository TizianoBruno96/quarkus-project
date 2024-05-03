package dto.request;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class MyUserDTORequest {
    protected String name;
    protected String surname;
    protected String email;
    protected String username;
    protected String password;
    protected List<String> roles = new ArrayList<>();
    protected String description;
    protected byte[] image;
}
