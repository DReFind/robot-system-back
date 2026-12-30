package robot.systemback.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterVO {
  private Integer userId;
  private String account;
  private String password;
  private String email;
  private Integer roleId;
  private String remark;
}
