package csu.web.mypetstore.persistance;

import java.util.List;

import csu.web.mypetstore.domain.Category;

//Data Access Object
public interface CategoryDao {

    List<Category> getCategoryList();

    Category getCategory(String categoryId);

}
