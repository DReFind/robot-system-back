package robot.systemback.controller.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import robot.systemback.pojo.dto.ProductCategoryListDTO;
import robot.systemback.pojo.entity.Product;
import robot.systemback.pojo.vo.ProductCategoryListVO;
import robot.systemback.result.Result;
import robot.systemback.service.user.ProductCategoryService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/user/productCategory")
@Tag(name = "商品分类")
@Controller
public class ProductCategoryController {
    @Autowired
    private ProductCategoryService productCategoryService;
    @GetMapping("/list")
    @Operation(summary = "商品分类列表（左侧分类标签）")
    public Result<List<ProductCategoryListVO>> list() {
        log.info("商品分类列表（左侧分类标签）");
        List<ProductCategoryListVO> result=productCategoryService.list();
        if(result==null){
            return Result.error("查询的左侧导航栏为空");

        }
        return Result.success(result);

    }
    @GetMapping("/detail")
    @Operation(summary = "商品分类详情")
    public Result<List<Product>> detail(@RequestParam Integer id) {
        log.info("商品分类详情");
        List<Product> result=productCategoryService.detail(id);
        if(result==null){
            return Result.error("查询的商品分类详情为空");
        }
        return Result.success(result);
    }

}
