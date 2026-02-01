package utilities;

public class TestData {
    public static String username = ConfigReader.get("username");
    public static String password = ConfigReader.get("password");
    public static String location = ConfigReader.get("location");
    public static String deliveryTime = ConfigReader.get("deliveryTime");
}
