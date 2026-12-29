package server.model.product;
import shared.ProductSize;

public class ProductFactory {

    public static Product getProduct(ProductMenu menu, ProductSize size) {
       if(menu.isExtra()){
           return new ExtraProduct(menu,size);
       }
       return  new Pizza(menu,size);
    }

    public static Product getProduct(int menuId,ProductSize size) {

        return getProduct(ProductMenu.productMenuById(menuId),size);
    }
}
