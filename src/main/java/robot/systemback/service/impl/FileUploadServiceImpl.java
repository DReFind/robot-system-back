package robot.systemback.service.impl;

import io.minio.MinioClient;
import io.minio.errors.*;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import robot.systemback.pojo.vo.FileUploadVO;
import robot.systemback.service.FileUploadService;
import robot.systemback.utils.MinioTemplate;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

@Service
public class FileUploadServiceImpl implements FileUploadService {

    private final MinioClient minioClient;
    private final MinioTemplate minioTemplate;

    public FileUploadServiceImpl(MinioClient minioClient, MinioTemplate minioTemplate) {
        this.minioClient = minioClient;
        this.minioTemplate = minioTemplate;
    }

    @Override
    public FileUploadVO uploadFile(MultipartFile file, String type) {
        try {
            //先判断file是否为空
            if(file==null||file.isEmpty()){
                throw new IllegalArgumentException("文件不能为空");
            }
            //判断文件类型
            if(!type.equals("product")&&!type.equals("head-image")){
                throw new IllegalArgumentException("文件类型错误");
            }
            //判断文件名是否为空
            String fileName = file.getOriginalFilename();
            if(fileName==null||fileName.isEmpty()){
                throw new IllegalArgumentException("文件名不能为空");
            }
            //判断文件后缀是否不正确
            String suffix=fileName.substring(fileName.lastIndexOf("."));
            if(!suffix.equals(".jpg")&&!suffix.equals(".jpeg")&&!suffix.equals(".png")&&!suffix.equals(".gif")){
                System.out.println("文件后缀为："+suffix);
                throw new IllegalArgumentException("文件后缀错误");
            }
            //判断文件大小是否超过100MB
            if(file.getSize()>100*1024*1024){
                throw new IllegalArgumentException("文件大小不能超过100MB");
            }
            //上传文件到minio
            String FName= UUID.randomUUID().toString()+suffix;
            //生成minio对象名字
            String ObjectName= "head-image"+"/"+FName;
            //上传文件到minio
            String bucketName="robot-system";
            try (InputStream inputStream = file.getInputStream()){
                minioTemplate.putObject(
                        bucketName,
                        ObjectName,
                        inputStream,
                        file.getSize()
                );
                //获取文件访问路径
                String url=minioTemplate.getObjectURL(bucketName,ObjectName);
                FileUploadVO fileUploadVO=new FileUploadVO();
                fileUploadVO.setFileName(FName);

                fileUploadVO.setUrl(url);
                fileUploadVO.setObjectName(ObjectName);
                return fileUploadVO;
            } catch (ServerException e) {
                    throw new RuntimeException(e);
            } catch (InsufficientDataException e) {
                throw new RuntimeException(e);
            } catch (ErrorResponseException e) {
                throw new RuntimeException(e);
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            } catch (InvalidKeyException e) {
                throw new RuntimeException(e);
            } catch (InvalidResponseException e) {
                throw new RuntimeException(e);
            } catch (XmlParserException e) {
                throw new RuntimeException(e);
            } catch (InternalException e) {
                throw new RuntimeException(e);
            }

        }
        catch (IOException e){
            throw new RuntimeException("文件上传失败"+e.getMessage());
        }


    }
}
