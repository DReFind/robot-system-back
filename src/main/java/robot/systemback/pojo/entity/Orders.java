package robot.systemback.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orders {

  private long id;
  private long userId;
  private long salesId;
  private double totalAmount;
  private long payStatus;
  private long orderStatus;
  private String receiverName;
  private String receiverPhone;
  private String receiverAddress;
  private String remark;
  private LocalDateTime createTime;
  private LocalDateTime updateTime;
  private long defFlag;


}
