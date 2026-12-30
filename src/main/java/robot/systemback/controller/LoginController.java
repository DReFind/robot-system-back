package robot.systemback.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import robot.systemback.config.JwtClaimsConstant;
import robot.systemback.config.JwtProperties;
import robot.systemback.pojo.dto.LoginDTO;
import robot.systemback.pojo.dto.RegisterDTO;
import robot.systemback.pojo.entity.User;
import robot.systemback.pojo.vo.LoginVO;
import robot.systemback.pojo.vo.RegisterVO;
import robot.systemback.result.Result;
import robot.systemback.service.LoginService;
import robot.systemback.utils.JWTUtils;

import java.util.HashMap;
import java.util.Map;

@RestController
@Slf4j
@Tag(name="登录接口")
@RequestMapping
public class LoginController {
    @Autowired
    private LoginService loginService;
    @Autowired
    private JwtProperties jwtProperties;
    @PostMapping("/login")
    @Operation(summary="登录")
    public Result<LoginVO> login(@RequestBody LoginDTO loginDTO) {
        log.info("登录");


        User user =loginService.login(loginDTO);
        if (user == null) {
            log.error("账号或密码错误");

            return Result.error("账号或密码错误");
        }else{
            LoginVO loginVO = new LoginVO();
            loginVO.setId(user.getUserId());
            loginVO.setAccount(user.getAccount());
            loginVO.setName(user.getName());
//            String role_name=new String();
//
//            if(user.getRoleId() == 1){
//                role_name="管理员";
//            }
//            else if(user.getRoleId() == 2){
//                role_name="商家";
//            }
//            else{
//                role_name="用户";
//            }
            loginVO.setRole_name(user.getRoleId());
            Map<String,Object> claims = new HashMap<>();
            claims.put(JwtClaimsConstant.ACCOUNT,user.getAccount());
            claims.put(JwtClaimsConstant.NAME,user.getName());

            claims.put(JwtClaimsConstant.ROLE_ID,user.getRoleId());


            claims.put(JwtClaimsConstant.USER_ID,user.getUserId());

            String token =JWTUtils.createJWT(jwtProperties.getAdminSecretKey()
            ,jwtProperties.getAdminTtl(),claims);
            loginVO.setToken(token);
            return Result.success(loginVO);
        }

    }
    @PostMapping("/register")
    @Operation(summary="用户角色注册")
    public Result<RegisterVO> register(@RequestBody RegisterDTO registerDTO) {
        log.info("注册");
        RegisterVO registerVO = loginService.register(registerDTO);
        if (registerVO == null) {
            log.error("注册失败");
            return Result.error("注册失败");
        }
        return Result.success(registerVO);
    }

}
