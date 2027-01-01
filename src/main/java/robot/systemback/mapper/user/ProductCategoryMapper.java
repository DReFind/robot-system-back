package robot.systemback.mapper.user;

import org.apache.ibatis.annotations.Mapper;
import robot.systemback.pojo.dto.ProductCategoryListDTO;
import robot.systemback.pojo.entity.Product;
import robot.systemback.pojo.vo.ProductCategoryListVO;

import java.util.List;

@Mapper
public interface ProductCategoryMapper {


    List<ProductCategoryListVO> list();

    List<Product> detail(Integer id);
}
