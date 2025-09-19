package com.example.springdemosecurity;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.util.Base64;
import java.security.Key;

public class SecretKey {
    public static void main(String[] args) {
        // HS512 alqoritmi üçün ən azı 512 bitlik (64 bayt) təhlükəsiz açar yaradır.
        // Bu, sizin istədiyinizdən daha uzun və güvənlidir.
        Key key = Keys.secretKeyFor(SignatureAlgorithm.HS512);

        // Açarın byte massivini Base64 formatına çevirir.
        String base64EncodedKey = Base64.getEncoder().encodeToString(key.getEncoded());

        System.out.println("Yeni və güvənli JWT gizli açarınız (HS512 üçün):");
        System.out.println(base64EncodedKey);
    }
}
