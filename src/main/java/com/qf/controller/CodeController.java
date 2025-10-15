package com.qf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

@Controller
public class CodeController {
    @RequestMapping("/creatImage")
    public void creatImage(HttpServletResponse response, HttpSession session) throws IOException {
        int heigh= 50;
        int width=120;
        //准备一个绘图工具，画布 RGB 三原色
        BufferedImage bImage = new BufferedImage(width, heigh, BufferedImage.TYPE_INT_RGB);
        //画笔对象
        Graphics g = bImage.getGraphics();
        //设置画布颜色
        g.setColor(Color.white);
        //填充个矩形
        g.fillRect(0, 0, width, heigh);
        //随机生成验证码
        String words="qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM0123456789";
        char chars[]=words.toCharArray();
        Random r= new Random();
        StringBuffer sb =new StringBuffer();
        for(int i=1;i<=4;i++) {
            int index =r.nextInt(chars.length);
            char c =chars[index];
            sb.append(c);
            Font font = new Font("Arial",Font.BOLD,25);
            int red = r.nextInt(255);
            int green= r.nextInt(255);
            int blue =r.nextInt(255);
            Color color= new Color(red,green,blue);
            g.setFont(font);
            g.setColor(color);
            g.drawString(String.valueOf(c), (width/6)*i, 30);
        }
        session.setAttribute("code", sb.toString());
        System.out.println("验证码是："+sb.toString());

        //绘制干扰线
        for(int i=0;i<10;i++) {
            int red = r.nextInt(255);
            int green= r.nextInt(255);
            int blue =r.nextInt(255);
            Color color= new Color(red,green,blue);
            g.setColor(color);
            int x0= r.nextInt(width);
            int y0 = r.nextInt(heigh);
            int x1= r.nextInt(width);
            int y1 = r.nextInt(heigh);
            g.drawLine(x0, y0, x1, y1);
        }
        //response.setContentType("text/html;charset=utf-8");
        response.setContentType("image/jpg");
        ImageIO.write(bImage, "jpg", response.getOutputStream());

    }
}
