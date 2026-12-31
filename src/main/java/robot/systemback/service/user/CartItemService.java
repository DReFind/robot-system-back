package robot.systemback.service.user;

import robot.systemback.pojo.dto.CartItemAddDTO;
import robot.systemback.pojo.dto.CartItemUpdateDTO;
import robot.systemback.pojo.vo.CartItemAddVO;
import robot.systemback.pojo.vo.CartItemSelectVO;

import java.util.List;

public interface CartItemService {

    CartItemAddVO addCartItem(CartItemAddDTO cartItemAddDTO);

    List<CartItemSelectVO> selectCartItem(Long userId);

    int updateCartItem(CartItemUpdateDTO cartItemUpdateDTO);

    int deleteCartItem(Long id,Long userId);
}
