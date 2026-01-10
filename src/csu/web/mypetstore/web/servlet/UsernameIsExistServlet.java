package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.service.AccountService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/usernameIsExist")
public class UsernameIsExistServlet extends HttpServlet {

    private final AccountService accountService = new AccountService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/plain;charset=UTF-8");
        
        PrintWriter out = resp.getWriter();
        
        String username = req.getParameter("username");
        
        if (username == null || username.trim().isEmpty()) {
            out.print("empty");
            return;
        }
        
        boolean exists = accountService.isUsernameExist(username);
        
        if (exists) {
            out.print("Exist");
        } else {
            out.print("Not Exist");
        }
    }
}