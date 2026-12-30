package robot.systemback.controller.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import robot.systemback.pojo.entity.Product;
import robot.systemback.pojo.vo.BannerVO;
import robot.systemback.pojo.vo.UserIndexProductDetailVO;
import robot.systemback.pojo.vo.UserIndexProductPhotoVO;
import robot.systemback.pojo.vo.UserIndexProductVO;
import robot.systemback.result.Result;
import robot.systemback.service.user.IndexService;

import java.util.List;

@Slf4j
@RestController
@Controller
@Tag(name = "首页")
@RequestMapping("/user/index")
public class IndexController {
    @Autowired
    private IndexService indexService;
    //获取轮播图
    @GetMapping("/lunbo")
    @Operation(summary = "获取轮播图")
    public Result<List<BannerVO>> lunbo() {
        log.info("获取轮播图");
        List<BannerVO> bannerVOList = indexService.lunbo();
        if (bannerVOList == null || bannerVOList.isEmpty()) {
            log.error("获取轮播图失败");
            throw new RuntimeException("获取轮播图失败");
        }
        return Result.success(bannerVOList);
    }
    //获取商品列表
    @GetMapping("/product")
    @Operation(summary = "获取商品列表")
    public Result<List<UserIndexProductVO>> product() {
        log.info("获取商品列表");
        List<UserIndexProductVO> userIndexProductVOList = indexService.product();
        if (userIndexProductVOList == null || userIndexProductVOList.isEmpty()) {
            log.error("获取商品列表失败");
            throw new RuntimeException("获取商品列表失败");
        }
        return Result.success(userIndexProductVOList);
    }
    //获取商品详细的图片
    @GetMapping("/productPhoto")
    @Operation(summary = "根据Id获取商品详细的图片")
    public Result<UserIndexProductPhotoVO> productPhoto(@RequestParam Integer id) {
        log.info("获取商品详细的图片");
        UserIndexProductPhotoVO userIndexProductPhotoVOList = indexService.productPhoto(id);
        if (userIndexProductPhotoVOList == null ) {
            log.error("获取商品详细的图片失败");
            throw new RuntimeException("获取商品详细的图片失败");
        }
        return Result.success(userIndexProductPhotoVOList);
    }
    //根据Id显示商品的详细
    @GetMapping("/productDetail")
    @Operation(summary = "根据Id显示商品的详细")
    public Result<UserIndexProductDetailVO> productDetail(@RequestParam Integer id) {
        log.info("根据Id显示商品的详细");
        UserIndexProductDetailVO userIndexProductDetailVOList = indexService.productDetail(id);
        if (userIndexProductDetailVOList == null ) {
            log.error("根据Id显示商品的详细失败");
            throw new RuntimeException("根据Id显示商品的详细失败");
        }
        return Result.success(userIndexProductDetailVOList);
    }
    /// TODO 首页的小红心接口
    /// TODO 轮播图中的了解更多和立即选购
    @GetMapping("/search")
    @Operation(summary = "搜索商品")
    public Result<List<Product>> search(@RequestParam String keyword) {
        log.info("搜索商品");
        if(keyword == null || keyword.isEmpty()){
            log.error("搜索关键词为空");
            return Result.error("搜索关键词为空");
        }
        List<Product> productVOList = indexService.search(keyword);
        if (productVOList == null || productVOList.isEmpty()) {
            log.error("搜索商品失败");
            return Result.error("搜索商品失败");
        }
        return Result.success(productVOList);
    }
}