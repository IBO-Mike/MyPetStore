package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.domain.Account;
import csu.web.mypetstore.service.CartService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

import static csu.web.mypetstore.service.LogService.logView;

public class CartFormServlet extends HttpServlet {

    private static final String CART_FORM = "/WEB-INF/jsp/cart/cart.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession();
        String userId = (String) session.getAttribute("loginUserId");

        if (userId == null) {
            logView(session,req,"登录界面");
            session.setAttribute("nowPage","/WEB-INF/jsp/account/signon.jsp");
            resp.sendRedirect("signOnForm");
            return;
        }

        CartService cartService = new CartService();
        int cartId = cartService.getCartId(userId);

        req.setAttribute("cartList", cartService.loadCart(cartId));
        req.setAttribute("subTotal", cartService.calculateSubTotal(cartId));

        Account loginAccount = (Account) session.getAttribute("loginAccount");
        if(loginAccount == null){
            resp.sendRedirect("signOnForm");
        }else{
            session.setAttribute("nowPage",CART_FORM);
            logView(session,req,"购物车");
            req.getRequestDispatcher(CART_FORM).forward(req,resp);
        }
    }
}
