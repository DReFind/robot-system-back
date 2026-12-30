package robot.systemback.service.impl.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import robot.systemback.mapper.user.IndexMapper;
import robot.systemback.pojo.entity.Product;
import robot.systemback.pojo.vo.BannerVO;
import robot.systemback.pojo.vo.UserIndexProductDetailVO;
import robot.systemback.pojo.vo.UserIndexProductPhotoVO;
import robot.systemback.pojo.vo.UserIndexProductVO;
import robot.systemback.service.user.IndexService;

import java.util.List;

@Service
public class IndexServiceImpl implements IndexService {
    @Autowired
    private IndexMapper indexMapper;
    public List<BannerVO> lunbo() {
        List<BannerVO> bannerVOList = indexMapper.lunbo();
        if (bannerVOList == null || bannerVOList.isEmpty()) {
            throw new RuntimeException("轮播图为空");
        }
        return bannerVOList;
    }

    @Override
    public List<UserIndexProductVO> product() {

        List<UserIndexProductVO> userIndexProductVOList = indexMapper.product();

        for (UserIndexProductVO userIndexProductVO : userIndexProductVOList) {
            UserIndexProductDetailVO userIndexProductDetailVO = indexMapper.userIndexProductDetail(
                    userIndexProductVO.getId()
            );
            userIndexProductVO.setUserIndexProductDetailVO(userIndexProductDetailVO);
        }
        return userIndexProductVOList;
    }

    @Override
    public UserIndexProductPhotoVO productPhoto(Integer id) {
        // 从数据库中查询商品图片
        UserIndexProductPhotoVO userIndexProductPhotoVO = indexMapper.productPhoto(id);
        if (userIndexProductPhotoVO == null) {
            throw new RuntimeException("商品图片为空");
        }
        return userIndexProductPhotoVO;
    }

    @Override
    public UserIndexProductDetailVO productDetail(Integer id) {
        // 从数据库中查询商品详情
        UserIndexProductDetailVO userIndexProductDetailVO = indexMapper.userIndexProductDetail(id);
        if (userIndexProductDetailVO == null) {
            throw new RuntimeException("商品详情为空");
        }
        return userIndexProductDetailVO;
    }

    @Override
    public List<Product> search(String keyword) {
        List<Product> productList = indexMapper.search(keyword);
        return productList;
    }
}
