package csu.web.mypetstore.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import static csu.web.mypetstore.service.LogService.logView;

public class SignOnFormServlet extends HttpServlet {

    public static final String SIGN_ON_FORM = "/WEB-INF/jsp/account/signon.jsp";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        session.setAttribute("nowPage",SIGN_ON_FORM);
        logView(session,req,"登录界面");
        req.getRequestDispatcher(SIGN_ON_FORM).forward(req,resp);
    }
}