package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Account;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import static csu.web.mypetstore.service.LogService.logView;

public class NewAccountFormServlet extends HttpServlet {
    public static final String NEW_ACCOUNT_FORM = "/WEB-INF/jsp/account/newAccount.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        java.util.List<String> categories = java.util.Arrays.asList("DOGS", "CATS", "FISH", "REPTILES", "BIRDS");
        req.getSession().setAttribute("categories", categories);
        req.getRequestDispatcher(NEW_ACCOUNT_FORM).forward(req, resp);
        Account loginAccount = (Account) session.getAttribute("loginAccount");
        if(loginAccount == null){
            logView(session,req,"登录页面");
            session.setAttribute("nowPage","/WEB-INF/jsp/account/signon.jsp");
            resp.sendRedirect("signOnForm");
        }else{
            session.setAttribute("nowPage",NEW_ACCOUNT_FORM);
            logView(session,req,"注册页面");
            req.getRequestDispatcher(NEW_ACCOUNT_FORM).forward(req,resp);
        }
    }
}
