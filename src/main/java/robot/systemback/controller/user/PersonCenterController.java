package robot.systemback.controller.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import robot.systemback.pojo.dto.UserCenterUpdatePwDTO;
import robot.systemback.pojo.entity.Address;
import robot.systemback.pojo.entity.User;
import robot.systemback.result.Result;
import robot.systemback.service.impl.user.PersonCenterServiceImpl;
import robot.systemback.service.user.PersonCenterService;
import robot.systemback.service.user.ProductCategoryService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/user/person-center")
@Controller
@Tag(name = "用户中心")
public class PersonCenterController {
    @Autowired
    private PersonCenterService personCenterService;
    @GetMapping("get-info")
    @Operation(summary = "获取用户信息")
    public Result<User> getInfo() {
        log.info("获取用户信息");
        User user =personCenterService.getinfo();
        if(user == null){
            log.error("获取用户信息失败");
            return null;
        }
        return Result.success(user);
    }
    @PostMapping("update-info")
    @Operation(summary = "更新用户信息")
    public Result<String> updateInfo(@RequestBody User user) {
        log.info("更新用户信息");
        int rows = personCenterService.updateInfo(user);
        if(rows == 0){
            log.error("更新用户信息失败");
            return Result.error("更新用户信息失败");

        }
        return Result.success("更新成功");
    }
    @PostMapping("update-password")
    @Operation(summary = "更新用户密码")
    public Result<String> updatePassword(@RequestBody UserCenterUpdatePwDTO user) {
        log.info("更新用户密码");
        int rows = personCenterService.updatePassword(user);
        if(rows == 0){
            log.error("更新用户密码失败");
            return Result.error("更新用户密码失败");
        }
        return Result.success("更新成功");
    }

    @GetMapping("get-address")
    public Result<List<Address>> getAddress() {

        log.info("获取用户地址");
        List<Address> addressList = personCenterService.getAddress();
        if(addressList == null){
            log.error("获取用户地址失败");
            return null;
        }
        return Result.success(addressList);
    }
    @PostMapping("update-address")
    @Operation(summary = "更新用户地址")
    public Result<String> updateAddress(@RequestBody Address address) {
        log.info("更新用户地址");
        int rows = personCenterService.updateAddress(address);
        if(rows == 0){
            log.error("更新用户地址失败");
            return Result.error("更新用户地址失败");
        }
        return Result.success("更新成功");
    }
    @PostMapping("add-address")
    @Operation(summary = "添加用户地址")
    public Result<String> addAddress(@RequestBody Address address) {
        log.info("添加用户地址");
        int rows = personCenterService.addAddress(address);
        if(rows == 0){
            log.error("插入地址失败");
            return Result.error("插入地址失败");
        }
        return Result.success("添加成功");
    }
    @PostMapping("delete-address")
    @Operation(summary = "删除用户地址")
    public Result<String> deleteAddress(@RequestParam Integer id) {
        log.info("删除用户地址");
        int rows = personCenterService.deleteAddress(id);
        if(rows == 0){
            log.error("删除用户地址失败");
            return Result.error("删除用户地址失败");
        }
        return Result.success("删除成功");
    }
}
