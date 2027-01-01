package robot.systemback.service.user;

import robot.systemback.pojo.dto.ProductCategoryListDTO;
import robot.systemback.pojo.entity.Product;
import robot.systemback.pojo.vo.ProductCategoryListVO;

import java.util.List;

public interface ProductCategoryService {
    List<ProductCategoryListVO> list();

    List<Product> detail(Integer id);
}
