package robot.systemback.mapper.user;

import org.apache.ibatis.annotations.Mapper;
import robot.systemback.pojo.dto.CartItemAddDTO;
import robot.systemback.pojo.dto.CartItemUpdateDTO;
import robot.systemback.pojo.vo.CartItemAddVO;
import robot.systemback.pojo.vo.CartItemSelectVO;

import java.util.List;

@Mapper
public interface CartItemMapper {
    void addCartItem(CartItemAddDTO cartItemAddDTO);

    CartItemAddVO selectById(Long id);

    List<CartItemSelectVO> selectCartItem(Long userId);

    int updateCartItem(CartItemUpdateDTO cartItemUpdateDTO);

    int deleteCartItem(Long id, Long userId);
}
