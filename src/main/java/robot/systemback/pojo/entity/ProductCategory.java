package robot.systemback.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCategory {

  private long id;
  private String categoryName;
  private long parentId;
  private long sort;
  private long status;
  private long defFlag;
  private LocalDateTime createTime;
  private LocalDateTime updateTime;


}
