package csu.web.mypetstore.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class RegisterSuccessFormServlet extends HttpServlet {
    public static final String REGISTER_SUCCESS = "/WEB-INF/jsp/account/registerSuccess.jsp";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        session.setAttribute("nowPage",REGISTER_SUCCESS);
        req.getRequestDispatcher(REGISTER_SUCCESS).forward(req,resp);
    }
}