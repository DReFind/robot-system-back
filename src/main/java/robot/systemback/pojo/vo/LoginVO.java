package robot.systemback.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginVO {
    private String account;
    private String token;
    private String name;
    private Integer role_name;

    private Integer id;

}
