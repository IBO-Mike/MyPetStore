package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Account;
import csu.web.mypetstore.domain.Product;
import csu.web.mypetstore.service.AccountService;
import csu.web.mypetstore.service.CatalogService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class SignOnServlet extends HttpServlet {

    public static final String SIGN_ON_FORM = "/WEB-INF/jsp/account/signon.jsp";

    private String username;
    private String password;
    private String inputCaptcha;
    private String trueCaptcha;
    private String msg;
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        username = req.getParameter("username");
        password = req.getParameter("password");
        inputCaptcha = req.getParameter("inputCaptcha");
        inputCaptcha = inputCaptcha.toUpperCase();
        trueCaptcha = (String) session.getAttribute("captcha");
        trueCaptcha = trueCaptcha.toUpperCase();

        if(!inputCaptcha.equals(trueCaptcha)){
            msg="图形验证码错误";
            req.setAttribute("signOnMsg",msg);
            req.getRequestDispatcher(SIGN_ON_FORM).forward(req,resp);
        }
        else{
            if(!validate()){
                req.setAttribute("signOnMsg",msg);
                req.getRequestDispatcher(SIGN_ON_FORM).forward(req,resp);
            }else{
                AccountService accountService = new AccountService();
                Account loginAccount = accountService.getAccount(username,password);
                if(loginAccount == null){
                    msg = "用户名或密码错误";
                    req.setAttribute("signOnMsg",msg);
                    req.getRequestDispatcher(SIGN_ON_FORM).forward(req,resp);
                } else{
                    loginAccount.setPassword(null);
                    session.setAttribute("loginAccount",loginAccount);
                    session.setAttribute("loginUserId", loginAccount.getUsername());

                    CatalogService catalogService = new CatalogService();
                    List<Product> myList = catalogService.getProductListByCategory(loginAccount.getFavouriteCategoryId());
                    session.setAttribute("myList",myList);

                    resp.sendRedirect("mainForm");
                }
            }
        }

    }
    private boolean validate(){
        if(username == null || username.isEmpty()){
            msg="用户名不能为空";
            return false;
        }
        if(password == null || password.isEmpty()){
            msg="密码不能为空";
            return false;
        }
        return true;
    }
}
