package com.sylph.sanctuary.controller.login;

import com.google.code.kaptcha.Producer;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.model.User;
import com.sylph.sanctuary.service.UserService;
import org.apache.tomcat.util.http.fileupload.ByteArrayOutputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.image.BufferedImage;

@Controller
public class LoginController {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private Producer producer;

    @Autowired
    private UserService userService;


    //登录
    @RequestMapping("/login")
    public String loginView() {
        return "admin/login";
    }

    @ResponseBody
    @RequestMapping("/login_check")
    public String loginCheck(@RequestBody User user, HttpServletRequest request) {
        String captcha = (String) request.getSession().getAttribute("captcha");
        if (user != null)
        {
            User users = userService.login(user.getUsername(), user.getPassword());
            if (users == null)
            {
                return "passwordError";
            }
            else
                if (!captcha.equals(user.getCaptcha()))
                {
                    return "captchaError";
                }
            LoginSession.setUserInSession(users);
            request.getSession().setAttribute("loginName", users.getUsername());
            if (users.getType() == 2)
            {
                return "teacherSuccess";
            }
            else
                if (users.getType() == 1)
                {
                    return "adminSuccess";
                }
                else
                {
                    return "success";
                }
        }
        else
        {
            return "userNull";
        }
    }

    //生成验证码
    @GetMapping("/defaultKaptcha")
    public void defaultKaptcha(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse)
            throws Exception {
        byte[] captchaChallengeAsJpeg = null;
        ByteArrayOutputStream jpegOutputStream = new ByteArrayOutputStream();
        try {
            //生产验证码字符串并保存到session中
            String createText = producer.createText();
            httpServletRequest.getSession().setAttribute("captcha", createText);
            //使用生产的验证码字符串返回一个BufferedImage对象并转为byte写入到byte数组中
            BufferedImage challenge = producer.createImage(createText);
            ImageIO.write(challenge, "jpg", jpegOutputStream);
        } catch (IllegalArgumentException e) {
            httpServletResponse.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        //定义response输出类型为image/jpeg类型，使用response输出流输出图片的byte数组
        captchaChallengeAsJpeg = jpegOutputStream.toByteArray();
        httpServletResponse.setHeader("Cache-Control", "no-store");
        httpServletResponse.setHeader("Pragma", "no-cache");
        httpServletResponse.setDateHeader("Expires", 0);
        httpServletResponse.setContentType("image/jpeg");
        ServletOutputStream responseOutputStream =
                httpServletResponse.getOutputStream();
        responseOutputStream.write(captchaChallengeAsJpeg);
        responseOutputStream.flush();
        responseOutputStream.close();
    }

    @RequestMapping("/register")
    public String reqView() {
        return "admin/regist";
    }

    @ResponseBody
    @RequestMapping("/register_check")
    public String registDo(@RequestBody User user) {
        String password = user.getPassword();
        user.setPassword(DigestUtils.md5DigestAsHex(password.getBytes()));
        //普通学生注册
        if(userService.selectByUserName(user.getUsername()) == null){
            user.setTypeName("普通学生");
            user.setType(0);
            userService.insert(user);
            return "success";
        }
        return "exist";
    }

    //邮箱找回
    @RequestMapping("/mail")
    public String mailView() {
        return "client/html/mail";
    }

    //注销处理
    @RequestMapping("/logout")
    public String invalidate(HttpSession session) {
        session.invalidate();
        return "redirect:login.jsp";
    }

}
