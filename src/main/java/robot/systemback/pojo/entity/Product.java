package robot.systemback.pojo.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

  private long id;
  private String productName;
  private long categoryId;
  private long merchantId;
  private String productCode;
  private String brand;
  private String model;
  private String batteryLife;
  private String loadCapacity;
  private String ScreenSize;
  private double price;
  private long stock;
  private long sales;
  private String coverImage;
  private String description;
  private String specifications;
  private long status;
  private long createdBy;
  private LocalDateTime createTime;
  private LocalDateTime updateTime;
  private long defFlag;


}
