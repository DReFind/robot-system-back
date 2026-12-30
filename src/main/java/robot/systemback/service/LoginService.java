package robot.systemback.service;

import org.springframework.beans.factory.annotation.Autowired;
import robot.systemback.pojo.dto.LoginDTO;
import robot.systemback.pojo.dto.RegisterDTO;
import robot.systemback.pojo.entity.User;
import robot.systemback.pojo.vo.RegisterVO;

public interface LoginService {
    User login(LoginDTO loginDTO);


    RegisterVO register(RegisterDTO registerDTO);
}
