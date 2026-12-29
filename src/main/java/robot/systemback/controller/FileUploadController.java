package robot.systemback.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import robot.systemback.pojo.vo.FileUploadVO;
import robot.systemback.service.FileUploadService;
@Tag(name = "文件上传")
@RequestMapping("/file")
@Slf4j
@RestController
@Controller
public class FileUploadController {
    @Autowired
    private FileUploadService fileUploadService;
    @PostMapping("/upload")
    @Operation(summary = "文件上传")
    public  FileUploadVO uploadFile(@RequestParam("file") MultipartFile file,
                                          @RequestParam("type") String type)
    {
        log.info("文件上传");
        FileUploadVO fileUploadVO = fileUploadService.uploadFile(file, type);
        if(fileUploadVO == null){
            log.error("文件上传失败");
            throw new RuntimeException("文件上传失败");
        }
        return fileUploadVO;
/// TODO 管理员端需要写一个上传轮播图的接口
    }
}
