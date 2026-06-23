package com.bai2;

import com.bai2.service.SecureTokenService;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class Bai2ApplicationTests {

    @Autowired
    private SecureTokenService service;

    @Test
    void testJwtSecurity() {

        String validToken = service.generateAccessToken("user01");

        System.out.println("Valid Token:");
        System.out.println(validToken);

        System.out.println(
                "Validate = "
                        + service.validateToken(validToken)
        );

        Claims claims = service.getClaims(validToken);

        long diff =
                claims.getExpiration().getTime()
                        - claims.getIssuedAt().getTime();

        System.out.println(
                "Lifetime Minutes: "
                        + diff / 1000 / 60
        );

        assertEquals(15, diff / 1000 / 60);
    }

}
