
package robot.systemback.pojo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.simpleframework.xml.Default;

@Data
public class RegisterDTO {

    /**
     * 用户账号
     */
    @NotBlank(message = "账号不能为空")
    @Size(min = 4, max = 20, message = "账号长度必须在4到20位之间")
    private String account;

    /**
     * 登录密码
     */
    @NotBlank(message = "密码不能为空")
    @Size(min = 4, max = 20, message = "密码长度必须在6到20位之间")
    private String password;

    /**
     * 确认密码
     */
    @NotBlank(message = "确认密码不能为空")
    private String confirmPassword;

    /**
     * 手机号
     */
    @NotBlank(message = "手机号不能为空")
    @Pattern(
            regexp = "^1[3-9]\\d{9}$",
            message = "手机号格式不正确"
    )
    private String phone;

    /**
     * 邮箱
     */
    @Email(message = "邮箱格式不正确")
    private String email;
    /**
     * 注册类型：USER-普通用户，MERCHANT-商家
     */
    @NotBlank(message = "请选择注册类型")
    @Pattern(regexp = "USER|MERCHANT", message = "注册类型不正确")
    private String registerType;
    private Integer roleId;
    /**
     * 用户昵称
     */
    @NotBlank(message = "昵称不能为空")
    @Size(max = 30, message = "昵称不能超过30个字符")
    private String username;
}
