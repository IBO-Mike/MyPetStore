package csu.web.mypetstore.web.servlet;

import csu.web.mypetstore.service.CartService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Map;

import static csu.web.mypetstore.service.LogService.logCartAction3;

public class UpdateCartServlet extends HttpServlet {

    private static final String CART_FORM = "/WEB-INF/jsp/cart/cart.jsp";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession();
        String userId = (String) session.getAttribute("loginUserId");
        if (userId == null) {
            resp.sendRedirect("signOnForm");
            return;
        }

        CartService cartService = new CartService();
        int cartId = cartService.getCartId(userId);

        Map<String, String[]> map = req.getParameterMap();

        for (String itemId : map.keySet()) {
            try {
                int quantity = Integer.parseInt(map.get(itemId)[0]);

                if (quantity < 1) {
                    cartService.removeItem(cartId, itemId);
                } else {
                    cartService.changeQuantity(cartId, itemId, quantity);
                }

            } catch (NumberFormatException ignore) {}
        }

        req.setAttribute("cartList", cartService.loadCart(cartId));
        req.setAttribute("subTotal", cartService.calculateSubTotal(cartId));
        logCartAction3(session,req,"更新");
        req.getRequestDispatcher(CART_FORM).forward(req, resp);
    }
}
