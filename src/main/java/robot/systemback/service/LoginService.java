package robot.systemback.service;

import org.springframework.beans.factory.annotation.Autowired;
import robot.systemback.pojo.dto.LoginDTO;
import robot.systemback.pojo.entity.User;

public interface LoginService {
    User login(LoginDTO loginDTO);



}
