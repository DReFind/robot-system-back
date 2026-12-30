package robot.systemback.service.impl;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import robot.systemback.mapper.LoginMapper;
import robot.systemback.pojo.dto.LoginDTO;
import robot.systemback.pojo.dto.RegisterDTO;
import robot.systemback.pojo.entity.User;
import robot.systemback.pojo.vo.RegisterVO;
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

    @Override
    public RegisterVO register(RegisterDTO registerDTO) {
        LoginMapper.register(registerDTO);
        RegisterVO registerVO = LoginMapper.selectByAccount(registerDTO.getAccount());;
        if(registerDTO.getRegisterType().equals("USER")){
            registerVO.setRoleId(1);
            registerDTO.setRoleId(1);
        }else{
            registerVO.setRoleId(2);
            registerDTO.setRoleId(2);
        }
       LoginMapper.setRoleId(registerVO);

        if(registerVO == null){
            throw new RuntimeException("注册失败");
        }
        return registerVO;
    }
}
