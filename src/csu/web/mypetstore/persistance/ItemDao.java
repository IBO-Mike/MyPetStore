package csu.web.mypetstore.persistance;

import java.util.List;
import java.util.Map;

import csu.web.mypetstore.domain.Item;

public interface ItemDao {

    void updateInventoryQuantity(Map<String, Object> param);

    int getInventoryQuantity(String itemId);

    List<Item> getItemListByProduct(String productId);

    Item getItem(String itemId);

}
