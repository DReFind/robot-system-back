package robot.systemback.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class ProductImage {

  private long id;
  private long productId;
  private String imageUrl;
  private long sort;
  private LocalDateTime createTime;
  private long defFlag;


}
