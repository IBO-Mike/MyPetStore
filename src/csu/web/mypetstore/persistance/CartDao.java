package csu.web.mypetstore.persistance;

import csu.web.mypetstore.domain.CartItem;
import java.util.List;

public interface CartDao {

    int getOrCreateCartId(String userId);

    List<CartItem> getCartItemList(int cartId);

    void addItem(int cartId, CartItem cartItem);

    void updateItemQuantity(int cartId, String itemId, int quantity);

    void deleteItem(int cartId, String itemId);

    void clearCart(int cartId);

}
