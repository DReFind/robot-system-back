package robot.systemback.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemUpdateDTO {
    private Long userId;
    private Long cartId;
    private Integer productId;
    private Integer selected;
    private Integer quantity;
    private String subtotal;
    private Integer defFlag;
    private LocalDateTime updateTime;

}
