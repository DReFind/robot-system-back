package robot.systemback.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemSelectDTO {
    private Integer defFlag=1;
    private Integer selected=1;

}
