package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Account;
import csu.web.mypetstore.domain.Product;
import csu.web.mypetstore.service.AccountService;
import csu.web.mypetstore.service.CatalogService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class EditAccountServlet extends HttpServlet {

    private final AccountService accountService = new AccountService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Account loginAccount = (Account)session.getAttribute("loginAccount");
        // 更新基础信息
        loginAccount.setFirstName(req.getParameter("account.firstName"));
        loginAccount.setLastName(req.getParameter("account.lastName"));
        loginAccount.setEmail(req.getParameter("account.email"));
        loginAccount.setAddress1(req.getParameter("account.address1"));
        loginAccount.setAddress2(req.getParameter("account.address2"));
        loginAccount.setCity(req.getParameter("account.city"));
        loginAccount.setState(req.getParameter("account.state"));
        loginAccount.setZip(req.getParameter("account.zip"));
        loginAccount.setCountry(req.getParameter("account.country"));
        loginAccount.setPhone(req.getParameter("account.phone"));
        loginAccount.setLanguagePreference(req.getParameter("account.languagePreference"));
        loginAccount.setFavouriteCategoryId(req.getParameter("account.favouriteCategoryId"));

        accountService.updateAccount(loginAccount);

        loginAccount = accountService.getAccount(loginAccount.getUsername());

        session.setAttribute("loginAccount", loginAccount);

        CatalogService catalogService = new CatalogService();
        List<Product> myList = catalogService.getProductListByCategory(loginAccount.getFavouriteCategoryId());
        session.setAttribute("myList",myList);

        resp.sendRedirect("accountInformationForm");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        java.util.List<String> languages = java.util.Arrays.asList("English", "Japanese", "Chinese");
        java.util.List<String> categories = java.util.Arrays.asList("DOGS", "CATS", "FISH", "REPTILES", "BIRDS");
        req.getSession().setAttribute("languages", languages);
        req.getSession().setAttribute("categories", categories);

        req.getRequestDispatcher("/WEB-INF/jsp/account/editAccountForm.jsp").forward(req, resp);
    }
}