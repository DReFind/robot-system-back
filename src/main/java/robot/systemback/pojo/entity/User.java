package robot.systemback.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

  private Integer  userId;
  private String account;
  private String password;
  private String email;
  private String picture;
  private String phone;
  private String name;
  private LocalDateTime updateTime;
  private LocalDateTime createTime;
  private Integer roleId;
  private Integer status;
  private Integer delFlag;
  private String remark;

}
