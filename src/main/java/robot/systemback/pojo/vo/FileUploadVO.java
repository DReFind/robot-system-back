package robot.systemback.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class FileUploadVO {
    private String fileName;
    private String ObjectName;//文件在minio中的名字
    private String url;//文件的url
}
