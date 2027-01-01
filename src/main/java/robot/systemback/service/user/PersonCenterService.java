package robot.systemback.service.user;

import robot.systemback.pojo.dto.UserCenterUpdatePwDTO;
import robot.systemback.pojo.entity.Address;
import robot.systemback.pojo.entity.User;

import java.util.List;

public interface PersonCenterService {


    User getinfo();

    int updateInfo(User user);

    int updatePassword(UserCenterUpdatePwDTO user);

    List<Address> getAddress();

    int updateAddress(Address address);

    int addAddress(Address address);

    int deleteAddress(Integer id);
}
