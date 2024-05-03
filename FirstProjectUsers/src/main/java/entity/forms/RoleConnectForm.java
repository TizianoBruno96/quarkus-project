package entity.forms;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RoleConnectForm {
    List<String> roles = new ArrayList<>();
    List<String> usernames = new ArrayList<>();
}
