package robot.systemback.mapper;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.apache.ibatis.annotations.Mapper;
import robot.systemback.pojo.dto.LoginDTO;
import robot.systemback.pojo.dto.RegisterDTO;
import robot.systemback.pojo.entity.User;
import robot.systemback.pojo.vo.RegisterVO;

@Mapper
public interface LoginMapper {

    User login(LoginDTO loginDTO);


    void register(RegisterDTO registerDTO);

    RegisterVO selectByAccount(@NotBlank(message = "账号不能为空") @Size(min = 4, max = 20, message = "账号长度必须在4到20位之间") String account);

    void setRoleId(RegisterVO registerVO);
}
