package robot.systemback.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UserCenterUpdatePwDTO {
    private String password;
    private Integer userId;
    private LocalDateTime updateTime;
}
