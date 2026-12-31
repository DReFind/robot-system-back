package robot.systemback.service.impl.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import robot.systemback.config.BaseContext;
import robot.systemback.mapper.user.CartItemMapper;
import robot.systemback.pojo.dto.CartItemAddDTO;
import robot.systemback.pojo.dto.CartItemUpdateDTO;
import robot.systemback.pojo.vo.CartItemAddVO;
import robot.systemback.pojo.vo.CartItemSelectVO;
import robot.systemback.service.user.CartItemService;

import java.util.List;

@Service
public class CartItemServiceImpl implements CartItemService {
    @Autowired
    private CartItemMapper cartItemMapper;

    @Override
    public CartItemAddVO addCartItem(CartItemAddDTO cartItemAddDTO) {
        // 从token中获取用户id
        long userId = (long) BaseContext.get("userId");
        cartItemAddDTO.setUserId(userId);
        cartItemMapper.addCartItem(cartItemAddDTO);
        CartItemAddVO cartItemAddVO = cartItemMapper.selectById(cartItemAddDTO.getId());
        if (cartItemAddVO == null) {
            return null;
        }
        return cartItemAddVO;
    }

    @Override
    public List<CartItemSelectVO> selectCartItem(Long userId)
    {
        List<CartItemSelectVO> cartItemSelectVOList = cartItemMapper.selectCartItem(userId);
        for (CartItemSelectVO cartItemSelectVO : cartItemSelectVOList) {
           Double price= Double.valueOf(cartItemSelectVO.getPrice());
            Double total=cartItemSelectVO.getQuantity()*price;
            cartItemSelectVO.setSubtotal(String.valueOf(total));
            //long userId = (long) BaseContext.get("userId");
            cartItemSelectVO.setUserId(userId);
        }
        if (cartItemSelectVOList == null) {
            return null;
        }
        return cartItemSelectVOList;
    }

    @Override
    public int updateCartItem(CartItemUpdateDTO cartItemUpdateDTO) {
        long userId = (long) BaseContext.get("userId");
        cartItemUpdateDTO.setUserId(userId);
        return cartItemMapper.updateCartItem(cartItemUpdateDTO);
    }

    @Override
    public int deleteCartItem(Long id,Long userId) {
        return cartItemMapper.deleteCartItem(id,userId);
    }
}