package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Account;
import csu.web.mypetstore.domain.Cart;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import static csu.web.mypetstore.service.LogService.logView;

public class EditAccountFormServlet extends HttpServlet {
    private static final String EDIT_ACCOUNT_FORM = "/WEB-INF/jsp/account/editAccount.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        java.util.List<String> languages = java.util.Arrays.asList("English", "Japanese", "Chinese");
        java.util.List<String> categories = java.util.Arrays.asList("DOGS", "CATS", "FISH", "REPTILES", "BIRDS");
        req.getSession().setAttribute("languages", languages);
        req.getSession().setAttribute("categories", categories);
        HttpSession session = req.getSession();
        Account loginAccount = (Account) session.getAttribute("loginAccount");
        if(loginAccount == null){
            logView(session,req,"登录界面");
            session.setAttribute("nowPage","/WEB-INF/jsp/account/signon.jsp");
            resp.sendRedirect("signOnForm");
        }else{
            session.setAttribute("nowPage",EDIT_ACCOUNT_FORM);
            logView(session,req,"修改用户信息");
            req.getRequestDispatcher(EDIT_ACCOUNT_FORM).forward(req,resp);
        }
    }
}