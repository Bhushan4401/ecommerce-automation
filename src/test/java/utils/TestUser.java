package utils;

import java.util.UUID;

/** Har test class ke liye ek unique user ka data */
public class TestUser {

    public final String name;
    public final String email;
    public final String password = "Test@1234";
    public final String firstName = "Rahul";
    public final String lastName = "Sharma";
    public final String company = "QA Labs";
    public final String address = "221B MG Road";
    public final String country = "India";
    public final String state = "Maharashtra";
    public final String city = "Pune";
    public final String zipcode = "411001";
    public final String mobile = "9876543210";

    private TestUser(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public static TestUser random() {
        String id = UUID.randomUUID().toString().substring(0, 8);
        return new TestUser("QA" + id, "qa_" + id + "@mailtest.com");
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : TestUser.java
 * KIS KI HAI     : Utility / Helper file
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/utils/TestUser.java
 * KYA KARTI HAI  : Random naam + email wala test user data banati hai (har baar unique)
 * NOTE           : Isme koi change nahi karna.
 */
