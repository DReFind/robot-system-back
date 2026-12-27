package robot.systemback.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class OrderDetail {

  private long id;
  private long orderId;
  private long productId;
  private String productName;
  private String productImage;
  private double price;
  private long quantity;
  private double subtotal;
  private long defFlag;


}
