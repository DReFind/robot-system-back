package robot.systemback.mapper;

import org.apache.ibatis.annotations.Mapper;
import robot.systemback.pojo.dto.LoginDTO;
import robot.systemback.pojo.entity.User;

@Mapper
public interface LoginMapper {

    User login(LoginDTO loginDTO);
}
