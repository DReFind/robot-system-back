package robot.systemback.mapper.user;

import org.apache.ibatis.annotations.Mapper;
import robot.systemback.pojo.dto.UserCenterUpdatePwDTO;
import robot.systemback.pojo.entity.Address;
import robot.systemback.pojo.entity.User;

import java.util.List;

@Mapper

public interface PersonCenterMapper {

    User getinfo(Long userId);

    int updateinfo(User user);

    int updatePassword(UserCenterUpdatePwDTO user);

    List<Address> getAddress(Long userId);

    int updateAddress(Address address);

    int insertAddress(Address address);

    int deleteAddress(Integer id);
}
