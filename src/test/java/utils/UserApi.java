package utils;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/** Website ki public API se test user banata / delete karta hai (fast aur stable test setup) */
public final class UserApi {

    private static final HttpClient CLIENT = HttpClient.newHttpClient();

    private UserApi() {
    }

    private static String api() {
        return ConfigReader.get("base.url") + "/api";
    }

    public static boolean createUser(TestUser u) {
        Map<String, String> form = new LinkedHashMap<>();
        form.put("name", u.name);
        form.put("email", u.email);
        form.put("password", u.password);
        form.put("title", "Mr");
        form.put("birth_date", "10");
        form.put("birth_month", "May");
        form.put("birth_year", "1995");
        form.put("firstname", u.firstName);
        form.put("lastname", u.lastName);
        form.put("company", u.company);
        form.put("address1", u.address);
        form.put("address2", "Near Metro Station");
        form.put("country", u.country);
        form.put("zipcode", u.zipcode);
        form.put("state", u.state);
        form.put("city", u.city);
        form.put("mobile_number", u.mobile);
        return send("POST", "/createAccount", form).contains("User created!");
    }

    public static boolean deleteUser(TestUser u) {
        Map<String, String> form = new LinkedHashMap<>();
        form.put("email", u.email);
        form.put("password", u.password);
        return send("DELETE", "/deleteAccount", form).contains("Account deleted!");
    }

    private static String send(String method, String path, Map<String, String> form) {
        try {
            String body = form.entrySet().stream()
                    .map(e -> encode(e.getKey()) + "=" + encode(e.getValue()))
                    .collect(Collectors.joining("&"));
            HttpRequest request = HttpRequest.newBuilder(URI.create(api() + path))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .method(method, HttpRequest.BodyPublishers.ofString(body))
                    .build();
            return CLIENT.send(request, HttpResponse.BodyHandlers.ofString()).body();
        } catch (Exception e) {
            throw new RuntimeException("API call failed: " + method + " " + path, e);
        }
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : UserApi.java
 * KIS KI HAI     : Utility / Helper file
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/utils/UserApi.java
 * KYA KARTI HAI  : automationexercise.com ki API se test user create / delete karti hai
 * NOTE           : Internet chahiye. Isme koi change nahi karna.
 */
