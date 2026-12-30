package robot.systemback.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemAddDTO {
    private Long id;
    private Integer productId;
    private Integer quantity;
    private long userId;
    private Integer defFlag=1;
    private Integer selected=1;

}
