package robot.systemback.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItem {

  private long id;
  private long userId;
  private long productId;
  private long quantity;
  private long selected;
  private LocalDateTime createTime;
  private LocalDateTime updateTime;
  private long defFlag;


}
