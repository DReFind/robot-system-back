package robot.systemback.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryLog {

  private long id;
  private long productId;
  private long changeType;
  private long changeQuantity;
  private long beforeStock;
  private long afterStock;
  private long operatorId;
  private String remark;
  private LocalDateTime createTime;
  private long defFlag;


}
