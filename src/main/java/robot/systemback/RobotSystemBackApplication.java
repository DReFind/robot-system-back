package robot.systemback;

import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import robot.systemback.mapper.LoginMapper;

@EnableTransactionManagement //开启注解方式的事务管理
@Slf4j
//@ServletComponentScan//启动时扫描过滤器
@MapperScan("robot.systemback.mapper")
@SpringBootApplication
public class RobotSystemBackApplication {

    public static void main(String[] args) {

        SpringApplication.run(RobotSystemBackApplication.class, args);
    }

}
