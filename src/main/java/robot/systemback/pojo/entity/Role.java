package robot.systemback.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Role {

  private long roleId;
  private String roleName;
  private String status;
  private String delFlag;
  private LocalDateTime createdTime;
  private LocalDateTime updatedTime;
  private String remark;

}
