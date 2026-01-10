package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Account;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import static csu.web.mypetstore.service.LogService.logView;

public class AccountInformationFormServlet extends HttpServlet {
    private static final String ACCOUNT_INFORMATION_FORM = "/WEB-INF/jsp/account/accountInformation.jsp";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Account loginAccount = (Account) session.getAttribute("loginAccount");
        if(loginAccount == null){
            logView(session,req,"登录界面");
            session.setAttribute("nowPage","/WEB-INF/jsp/account/signon.jsp");
            resp.sendRedirect("signOnForm");
        }else{
            session.setAttribute("nowPage",ACCOUNT_INFORMATION_FORM);
            logView(session,req,"用户信息");
            req.getRequestDispatcher(ACCOUNT_INFORMATION_FORM).forward(req,resp);
        }
    }
}
