package utils;

public class TestDataBuild {

    // ---------- LOGIN PAYLOAD ----------
    public String loginPayload(String username, String password) {

        return "{\n" +
                "  \"username\": \"" + username + "\",\n" +
                "  \"password\": \"" + password + "\"\n" +
                "}";
    }

    // ---------- ADD TO CART PAYLOAD ----------
    public String addToCartPayload(int userId, int productId, int quantity) {

        return "{\n" +
                "  \"userId\": " + userId + ",\n" +
                "  \"date\": \"2025-01-01\",\n" +
                "  \"products\": [\n" +
                "     {\n" +
                "       \"productId\": " + productId + ",\n" +
                "       \"quantity\": " + quantity + "\n" +
                "     }\n" +
                "  ]\n" +
                "}";
    }

    // ---------- UPDATE CART PAYLOAD ----------
    public String updateCartPayload(int userId, int productId, int quantity) {

        return "{\n" +
                "  \"userId\": " + userId + ",\n" +
                "  \"date\": \"2025-01-02\",\n" +
                "  \"products\": [\n" +
                "     {\n" +
                "       \"productId\": " + productId + ",\n" +
                "       \"quantity\": " + quantity + "\n" +
                "     }\n" +
                "  ]\n" +
                "}";
    }

    // ---------- ORDER PAYLOAD ----------
    public String orderPayload(int userId, int productId, int quantity) {

        return "{\n" +
                "  \"userId\": " + userId + ",\n" +
                "  \"date\": \"2025-01-02\",\n" +
                "  \"products\": [\n" +
                "     {\n" +
                "       \"productId\": " + productId + ",\n" +
                "       \"quantity\": " + quantity + "\n" +
                "     }\n" +
                "  ]\n" +
                "}";
    }
}
