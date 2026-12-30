package robot.systemback.pojo.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.simpleframework.xml.Default;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemAddVO {

  private Integer  id;
  
  //@Default(1)
  private Integer quantity=1;
  private Integer productId;
  private Integer defFlag;


}