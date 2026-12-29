package robot.systemback.pojo.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserIndexProductDetailVO {

  private String brand;
  private String model;
  private String batteryLife;
  private String loadCapacity;
  private String ScreenSize;


}
