package robot.systemback.mapper.user;

import org.apache.ibatis.annotations.Mapper;
import robot.systemback.pojo.entity.Product;
import robot.systemback.pojo.vo.BannerVO;
import robot.systemback.pojo.vo.UserIndexProductDetailVO;
import robot.systemback.pojo.vo.UserIndexProductPhotoVO;
import robot.systemback.pojo.vo.UserIndexProductVO;

import java.util.List;

@Mapper
public interface IndexMapper {
    List<BannerVO> lunbo();

    List<UserIndexProductVO> product();

    UserIndexProductDetailVO userIndexProductDetail(long id);

    UserIndexProductPhotoVO productPhoto(Integer id);

    List<Product> search(String keyword);
}
