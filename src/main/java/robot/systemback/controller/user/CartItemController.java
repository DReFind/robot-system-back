package robot.systemback.controller.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import robot.systemback.config.BaseContext;
import robot.systemback.pojo.dto.CartItemAddDTO;
import robot.systemback.pojo.dto.CartItemSelectDTO;
import robot.systemback.pojo.dto.CartItemUpdateDTO;
import robot.systemback.pojo.entity.CartItem;
import robot.systemback.pojo.vo.CartItemAddVO;
import robot.systemback.pojo.vo.CartItemSelectVO;
import robot.systemback.result.Result;
import robot.systemback.service.user.CartItemService;

import java.util.List;

@Data
@RestController
@Controller
@RequestMapping("/cartItem")
@Tag(name = "购物车接口")
@Slf4j
public class CartItemController {
    @Autowired
    private CartItemService cartItemService;
    @PostMapping("/add")
    @Operation(summary = "添加购物车")
    public Result<CartItemAddVO> addCartItem(@RequestBody CartItemAddDTO cartItemAddDTO) {
        log.info("添加购物车，商品id：{}，数量：{}", cartItemAddDTO.getProductId(), cartItemAddDTO.getQuantity());
        CartItemAddVO cartItemAddVO = cartItemService.addCartItem(cartItemAddDTO);
        if (cartItemAddVO.getId()==null) {
            return Result.error("添加购物车失败");
        }
        return Result.success(cartItemAddVO);
    }
    // 查询购物车
    @GetMapping("/select")
    @Operation(summary = "查询购物车")
    public Result<List<CartItemSelectVO>> selectCartItem(@RequestParam("userId") Long userId) {
         log.info("查询购物车，用户id：{}", userId);
         List<CartItemSelectVO> cartItemSelectVOList = cartItemService.selectCartItem(userId);
         if (cartItemSelectVOList==null) {
             return Result.error("查询购物车失败");
         }
         return Result.success(cartItemSelectVOList);
    }
    @PostMapping("/update")
    @Operation(summary = "更新购物车")
    public Result<String> updateCartItem(@RequestBody CartItemUpdateDTO cartItemUpdateDTO) {
        log.info("更新购物车，购物车id：{}，商品id：{}，数量：{}，是否选中：{}，是否默认：{}", cartItemUpdateDTO.getCartId(), cartItemUpdateDTO.getProductId(), cartItemUpdateDTO.getQuantity(), cartItemUpdateDTO.getSelected(), cartItemUpdateDTO.getDefFlag());
        int rows = cartItemService.updateCartItem(cartItemUpdateDTO);
        if (rows==0) {
            return Result.error("更新购物车失败");
        }
        return Result.success("更新购物车成功");
    }
//    @PostMapping("/delete")
//    @Operation(summary = "删除购物车")
//    public Result<String> deleteCartItem(@RequestParam("id") Long id,@RequestParam("userId") Long userId) {
//        log.info("删除购物车，购物车id：{}", id);
//        int rows = cartItemService.deleteCartItem(id,userId);
//        if (rows==0) {
//            return Result.error("删除购物车失败");
//        }
//        return Result.success("删除购物车成功");
//    }
@PostMapping("/delete")
@Operation(summary = "删除购物车")
public Result<String> deleteCartItem(@RequestParam("id") Long id) {

    Long userId = (Long) BaseContext.get("userId");

    int rows = cartItemService.deleteCartItem(id, userId);

    if (rows == 0) {
        return Result.error("删除购物车失败");
    }

    return Result.success("删除购物车成功");
}

}
