package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Account;
import csu.web.mypetstore.domain.Cart;
import csu.web.mypetstore.service.CartService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import static csu.web.mypetstore.service.LogService.logOrder;
import static csu.web.mypetstore.service.LogService.logView;

public class NewOrderFormServlet extends HttpServlet {
    public static final String NEW_ORDER_FORM = "/WEB-INF/jsp/order/newOrder.jsp";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        CartService cartService = new CartService();
        String userId = (String) session.getAttribute("loginUserId");
        int cartId = cartService.getCartId(userId);
        req.setAttribute("cartList", cartService.loadCart(cartId));
        req.setAttribute("subTotal", cartService.calculateSubTotal(cartId));
        Account loginAccount = (Account) session.getAttribute("loginAccount");
        if(loginAccount == null){
            logView(session,req,"登录界面");
            session.setAttribute("nowPage","/WEB-INF/jsp/account/signon.jsp");
            resp.sendRedirect("signOnForm");
        }else{
            session.setAttribute("nowPage",NEW_ORDER_FORM);
            logOrder(session,req);
            req.getRequestDispatcher(NEW_ORDER_FORM).forward(req,resp);
        }
    }
}
