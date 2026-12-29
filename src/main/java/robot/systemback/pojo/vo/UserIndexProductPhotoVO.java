package robot.systemback.pojo.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserIndexProductPhotoVO {

  private long id;

  private String coverImage;
  private Integer status;
  private Integer defFlag;


}
