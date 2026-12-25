package server.model.product;

import shared.ProductSize;

public class ProductFactory {

    public Product getProduct(ProductMenu menu, ProductSize size) {
       if(menu.isExtra()){
           return new ExtraProduct(menu,size);
       }
       return  new Pizza(menu,size);
    }

    public Product getProductFromId(int menuId,ProductSize size) {
        for(ProductMenu menu: ProductMenu.values()){
            if(menu.getMenuId() == menuId){
                return getProduct(menu,size);
            }
        }
      throw new IllegalArgumentException("Ogiltigt menuId");
    }
}
