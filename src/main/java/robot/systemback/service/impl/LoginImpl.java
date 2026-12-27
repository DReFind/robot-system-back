package robot.systemback.service.impl;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import robot.systemback.mapper.LoginMapper;
import robot.systemback.pojo.dto.LoginDTO;
import robot.systemback.pojo.entity.User;
import robot.systemback.service.LoginService;
@Service
public class LoginImpl implements LoginService {
    @Autowired
    private LoginMapper LoginMapper;

    @Override
    public User login(LoginDTO loginDTO) {
        User user =LoginMapper.login(loginDTO);
        return user;
    }
}
