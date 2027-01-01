package robot.systemback.service.impl.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import robot.systemback.config.BaseContext;
import robot.systemback.mapper.user.PersonCenterMapper;
import robot.systemback.pojo.dto.UserCenterUpdatePwDTO;
import robot.systemback.pojo.entity.Address;
import robot.systemback.pojo.entity.User;
import robot.systemback.service.user.PersonCenterService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PersonCenterServiceImpl implements PersonCenterService {
    @Autowired
    private PersonCenterMapper personCenterMapper;

    @Override
    public User getinfo() {
        Long userId = (Long) BaseContext.get("userId");

        User user = personCenterMapper.getinfo(userId);
        if(user == null){
//            log.error("获取用户信息失败");
            return null;
        }
        return user;
    }

    @Override
    public int updateInfo(User user) {
        user.setUpdateTime(LocalDateTime.now());
        int rows = personCenterMapper.updateinfo(user);
        return rows;
    }

    @Override
    public int updatePassword(UserCenterUpdatePwDTO user) {
        user.setUserId(Math.toIntExact((Long) BaseContext.get("userId")));
        return personCenterMapper.updatePassword(user);
    }

    @Override
    public List<Address> getAddress() {
        return personCenterMapper.getAddress((Long) BaseContext.get("userId"));
    }

    @Override
    public int updateAddress(Address address) {
        address.setUpdatedTime(LocalDateTime.now());
        return personCenterMapper.updateAddress(address);
    }

    @Override
    public int addAddress(Address address) {
        address.setUpdatedTime(LocalDateTime.now());
        address.setCreatedTime(LocalDateTime.now());
        address.setUserId(String.valueOf((Long) BaseContext.get("userId")));
        return personCenterMapper.insertAddress(address);
    }

    @Override
    public int deleteAddress(Integer id) {

        return personCenterMapper.deleteAddress(id);
    }
}
