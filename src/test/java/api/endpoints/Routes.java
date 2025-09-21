package api.endpoints;

/*
Swagger URI --> https://petstore.swagger.io

User APIs:
Create user (POST)    : https://petstore.swagger.io/v2/user
Get user (GET)        : https://petstore.swagger.io/v2/user/{username}
Update user (PUT)     : https://petstore.swagger.io/v2/user/{username}
Delete user (DELETE)  : https://petstore.swagger.io/v2/user/{username}

Pet APIs:
Add pet (POST)        : https://petstore.swagger.io/v2/pet
Get pet (GET)         : https://petstore.swagger.io/v2/pet/{petId}
Update pet (PUT)      : https://petstore.swagger.io/v2/pet
Delete pet (DELETE)   : https://petstore.swagger.io/v2/pet/{petId}

Store APIs:
Place order (POST)    : https://petstore.swagger.io/v2/store/order
Get order (GET)       : https://petstore.swagger.io/v2/store/order/{orderId}
Delete order (DELETE) : https://petstore.swagger.io/v2/store/order/{orderId}
Get inventory (GET)   : https://petstore.swagger.io/v2/store/inventory
*/

public class Routes {

    public static String base_url = "https://petstore.swagger.io/v2";

 // User APIs
    public static String post_url   = base_url + "/user";             // Create user
    public static String get_url    = base_url + "/user/{username}";  // Get user
    public static String update_url = base_url + "/user/{username}";  // Update user
    public static String delete_url = base_url + "/user/{username}";  // Delete user

    
 // Pet APIs
    public static String post_url_pet    = base_url + "/pet";
    public static String get_url_pet     = base_url + "/pet/{petId}";
    public static String update_url_pet  = base_url + "/pet";
    public static String delete_url_pet  = base_url + "/pet/{petId}";

    // Store APIs
    public static String post_url_store   = base_url + "/store/order";
    public static String get_url_store    = base_url + "/store/order/{orderId}";
    public static String delete_url_store = base_url + "/store/order/{orderId}";
    public static String get_url_inventory = base_url + "/store/inventory";
}
