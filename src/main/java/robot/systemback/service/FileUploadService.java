package robot.systemback.service;

import org.springframework.web.multipart.MultipartFile;
import robot.systemback.pojo.vo.FileUploadVO;

public interface FileUploadService {

    FileUploadVO uploadFile(MultipartFile file, String type);
}
