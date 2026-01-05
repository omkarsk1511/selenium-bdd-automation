package api;

import utils.ConfigReader;

public enum APIResources {

    LOGIN_API("loginEndpoint"),
    CART_API("cartEndpoint"),
    GET_PRODUCTS_API("getProductsEndpoint"),
    GET_SINGLE_PRODUCT_API("getSingleProductEndpoint"),
    UPDATE_CART_API("updateCartEndpoint"),
    DELETE_CART_API("deleteCartEndpoint"),
    ORDER_API("orderEndpoint");

    private String key;

    APIResources(String key) {
        this.key = key;
    }

    public String getResource() {
        return ConfigReader.get(key);
    }
}
