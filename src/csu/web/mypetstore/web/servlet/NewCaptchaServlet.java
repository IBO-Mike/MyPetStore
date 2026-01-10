package csu.web.mypetstore.web.servlet;

import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

public class NewCaptchaServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Random random = new Random();
        resp.setContentType("image/jpeg");
        resp.setHeader("Pragma", "no-cache");
        resp.setHeader("Cache-Control", "no-cache");
        resp.setDateHeader("Expires", 0);

        int width = 120, height = 40;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();

        g.setColor(new Color(random.nextInt(180) + 20,random.nextInt(180) + 20, random.nextInt(180) + 20));
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);
        g.setColor(Color.GRAY);
        for (int i = 0; i < 10; i++) {
            int x1 = random.nextInt(width);
            int y1 = random.nextInt(height);
            int x2 = random.nextInt(width);
            int y2 = random.nextInt(height);
            g.drawLine(x1, y1, x2, y2);
        }

        g.setColor(new Color(random.nextInt(50), random.nextInt(50), random.nextInt(50))); // 深灰/黑色
        for (int i = 0; i < 30; i++) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            g.fillOval(x, y, 2, 2);
        }

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder captcha = new StringBuilder();
        g.setFont(new Font("Arial", Font.BOLD, 27));

        Graphics2D g2d = (Graphics2D) g;
        for (int i = 0; i < 4; i++) {
            char c = chars.charAt(random.nextInt(chars.length()));
            captcha.append(c);
            float shearX = (random.nextFloat() - 0.5f) * 0.4f;
            g2d.shear(shearX, 0.02f);
            g2d.setColor(new Color(random.nextInt(180) + 20,
                    random.nextInt(180) + 20, random.nextInt(180) + 20));
            g2d.drawString(String.valueOf(c), 25 + i * 20, 30);
            g2d.shear(-shearX, -0.02f);
        }

        req.getSession().setAttribute("captcha", captcha.toString());
        ImageIO.write(image, "jpeg", resp.getOutputStream());
        g.dispose();
    }
}