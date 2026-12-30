package robot.systemback.service.user;

import robot.systemback.pojo.entity.Product;
import robot.systemback.pojo.vo.BannerVO;
import robot.systemback.pojo.vo.UserIndexProductDetailVO;
import robot.systemback.pojo.vo.UserIndexProductPhotoVO;
import robot.systemback.pojo.vo.UserIndexProductVO;

import java.util.List;

public interface IndexService {

    List<BannerVO> lunbo();

    List<UserIndexProductVO> product();

    UserIndexProductPhotoVO productPhoto(Integer id);

    UserIndexProductDetailVO productDetail(Integer id);

    List<Product> search(String keyword);
}
