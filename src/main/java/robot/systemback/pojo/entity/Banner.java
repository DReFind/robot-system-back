package robot.systemback.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Banner {

  private Integer  id;
  private String imageUrl;
  private Integer status;
  private LocalDateTime updateTime;
  private LocalDateTime createTime;
  private Integer delFlag;


}
