package robot.systemback.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemSelectVO {
    private Long userId;
    private Long cartId;
    private Integer productId;
    private String productName;
    private String coverImage;
    private Integer quantity;
    private String brand;
    private Integer stock;
    private String model;
    private String price;
    private Integer selected;

    private String subtotal;


}
