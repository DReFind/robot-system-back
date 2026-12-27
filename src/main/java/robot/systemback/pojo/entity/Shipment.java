package robot.systemback.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Shipment {

  private long id;
  private long orderId;
  private String logisticsCompany;
  private String trackingNo;
  private LocalDateTime shippingTime;
  private LocalDateTime deliveryTime;
  private String remark;
  private LocalDateTime createTime;
  private long defFlag;



}
