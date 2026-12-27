package robot.systemback.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Merchant {

  private long id;
  private String merchantName;
  private String contactName;
  private String contactPhone;
  private String address;
  private String description;
  private long status;
  private long defFlag;
  private LocalDateTime createTime;
  private LocalDateTime updateTime;


}
