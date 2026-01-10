package csu.web.mypetstore.persistance;

import java.util.List;

import csu.web.mypetstore.domain.Product;

public interface ProductDao {
    List<Product> getProductListByCategory(String categoryId);

    Product getProduct(String productId);

    Product getProductByName(String productName);

    List<Product> searchProductList(String keywords);
}
