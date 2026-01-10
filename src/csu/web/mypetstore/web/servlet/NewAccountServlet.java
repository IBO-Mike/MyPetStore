package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Account;
import csu.web.mypetstore.domain.Product;
import csu.web.mypetstore.service.AccountService;
import csu.web.mypetstore.service.CatalogService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class NewAccountServlet extends HttpServlet {
    public static final String REGISTER_FORM = "/WEB-INF/jsp/account/newAccount.jsp";
    private final AccountService accountService = new AccountService();
    private String username;
    private String password;
    private String repeatedPassword;
    private String msg;
    private String inputCaptcha;
    private String trueCaptcha;
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        req.setCharacterEncoding("UTF-8");

        username = req.getParameter("username");
        password = req.getParameter("password");
        repeatedPassword = req.getParameter("repeatedPassword");
        inputCaptcha = req.getParameter("inputCaptcha");
        inputCaptcha = inputCaptcha.toUpperCase();
        trueCaptcha = (String) session.getAttribute("captcha");
        trueCaptcha = trueCaptcha.toUpperCase();

        if(!inputCaptcha.equals(trueCaptcha)){
            msg="图形验证码错误";
            req.setAttribute("newAccountMsg",msg);
            req.getRequestDispatcher(REGISTER_FORM).forward(req,resp);
        }

        if(!validate()){
            req.setAttribute("newAccountMsg",msg);
            req.getRequestDispatcher(REGISTER_FORM).forward(req,resp);
        } else{
            Account loginAccount = accountService.getAccount(username);
            if(loginAccount != null){
                msg = "该用户名已存在";
                req.setAttribute("newAccountMsg",msg);
                req.getRequestDispatcher(REGISTER_FORM).forward(req,resp);
            } else{
                Account account = new Account();
                account.setUsername(req.getParameter("username"));
                account.setPassword(req.getParameter("password"));
                account.setFavouriteCategoryId(req.getParameter("account.favouriteCategoryId"));
                account.setEmail("");
                account.setFirstName("");
                account.setLastName("");
                account.setStatus("");
                account.setAddress1("");
                account.setAddress2("");
                account.setCity("");
                account.setState("");
                account.setZip("");
                account.setCountry("");
                account.setPhone("");
                account.setBannerName("");
                account.setLanguagePreference("");

                accountService.insertAccount(account);
                resp.sendRedirect("registerSuccessForm");
            }
        }
    }
    private boolean validate(){
        //判空
        if(username == null || username.isEmpty()){
            msg="用户名不能为空";
            return false;
        } else if(password == null || password.isEmpty()){
            msg="密码不能为空";
            return false;
        }
        //判断用户名
        if(username.length() < 5) {
            msg="用户名不能少于5位";
            return false;
        } else if(username.length() > 20) {
            msg="用户名不能多于20位";
            return false;
        }
        //判断密码
        if(password.length() < 8) {
            msg="密码不能少于8位";
            return false;
        } else if(password.length() > 20) {
            msg="密码不能多于20位";
            return false;
        }
        boolean numVis=false,charVis=false;
        for(int i=0;i<password.length();i++) {
            if(password.charAt(i)>='0'&&password.charAt(i)<='9') {
                numVis=true;
            }
            else if(password.charAt(i)>='A'&&password.charAt(i)<='Z') {
                charVis=true;
            }
            else if(password.charAt(i)>='a'&&password.charAt(i)<='z') {
                charVis=true;
            }
        }
        if(!numVis || !charVis) {
            msg="密码必须包含字母和数字";
            return false;
        }
        //判断重复密码
        if(!repeatedPassword.equals(password))
        {
            msg="两次密码输入不一致";
            return false;
        }
        return true;
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        java.util.List<String> categories = java.util.Arrays.asList("DOGS", "CATS", "FISH", "REPTILES", "BIRDS");
        req.getSession().setAttribute("categories", categories);

        req.getRequestDispatcher("/WEB-INF/jsp/account/newAccountForm.jsp").forward(req, resp);
    }
}
