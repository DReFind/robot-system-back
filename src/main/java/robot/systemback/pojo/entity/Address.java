package robot.systemback.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {

  private long id;
  private String userId;
  private String receiverName;
  private String receiverPhone;
  private String province;
  private String city;
  private String district;
  private String detailAddress;
  private long isDefault;
  private LocalDateTime createdTime;
  private LocalDateTime updatedTime;
  private String remark;


}
