package robot.systemback.service.impl.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import robot.systemback.mapper.user.ProductCategoryMapper;
import robot.systemback.pojo.dto.ProductCategoryListDTO;
import robot.systemback.pojo.entity.Product;
import robot.systemback.pojo.vo.ProductCategoryListVO;
import robot.systemback.service.user.ProductCategoryService;

import java.util.List;

@Service
public class ProductCategoryServiceImpl implements ProductCategoryService {
    @Autowired
    private ProductCategoryMapper productCategoryMapper;

    @Override
    public List<ProductCategoryListVO> list() {

        List<ProductCategoryListVO> result=productCategoryMapper.list();
        if(result==null){
            return null;
        }
        return result;
    }

    @Override
    public List<Product> detail(Integer id) {
        List<Product> result=productCategoryMapper.detail(id);
        if(result==null){
            return null;
        }
        return result;
    }


}
