package robot.systemback.pojo.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserIndexProductVO {

  private long id;
  private String productName;
  private long categoryId;
  private String productCode;
  private double price;
  private long stock;
  private long sales;
  private String coverImage;
  private String description;
  private String specifications;
  private long status;
  private long defFlag;
  private UserIndexProductDetailVO userIndexProductDetailVO;

}
