package com.qf.controller;

import com.qf.pojo.Admin;
import com.qf.pojo.ReaderInfo;
import com.qf.service.AdminService;
import com.qf.service.ReaderInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Controller
public class AdminController {
    @Autowired
    AdminService adminService;
    @Autowired
    ReaderInfoService readerInfoService;

    @RequestMapping("/loginAdmin")
    public String login(String captcha, Admin admin, Model model, HttpServletRequest request, HttpSession session) {
        String code = (String) session.getAttribute("code");
        //获取用户名与密码
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String amdinType = request.getParameter("adminType");
        if (code.equalsIgnoreCase(captcha)) {
            System.out.println("登入用户是" + admin);
            Admin adminLogin = adminService.login(admin);
            if (adminLogin != null) {
                session.setAttribute("adminLogin", adminLogin);
                //验证码正确则判断用户名和密码
                if (amdinType.equals("1")) {//管理员信息
                    //用户名和密码是否正确
                    Admin gadmin = adminService.queryUserByNameAndPassword(username, password);
                    if (gadmin == null) {//该用户不存在
                        model.addAttribute("msg", "用户名或密码错误");
                        return "forward:/login.jsp";//forward:转发（服务器内部） 写了之后转发请求不走视图解析器
                    }
                    session.setAttribute("user", admin);
                    session.setAttribute("type", "admin");
                } else {//来自读者信息表
                    ReaderInfo readerInfo = readerInfoService.queryUserInfoByNameAndPassword(username, password);
                    if (readerInfo == null) {
                        model.addAttribute("msg", "用户名或密码错误");
                        return "forward:/login.jsp";
                    }
                    session.setAttribute("user", readerInfo);
                    session.setAttribute("type", "reader");
                }
                return "index";
            } else {
                model.addAttribute("msg", "登入失败,用户名或密码错误");
                return "forward:/login.jsp";//forward:转发（服务器内部） 写了之后转发请求不走视图解析器
            }
        } else {
            model.addAttribute("message", "验证码错误");
            return "forward:/login.jsp";//forward:转发（服务器内部） 写了之后转发请求不走视图解析器
        }
    }

    @RequestMapping("/logout")
    public String logout(HttpSession session) {
        System.out.println("退出操作");
        //session失效
        session.invalidate();

        return "forward:/login.jsp";//重定向
    }
}
