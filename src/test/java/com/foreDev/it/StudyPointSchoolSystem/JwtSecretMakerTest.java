package com.foreDev.it.StudyPointSchoolSystem;

import javax.crypto.SecretKey;

import org.junit.jupiter.api.Test;

import io.jsonwebtoken.Jwts;
import jakarta.xml.bind.DatatypeConverter;

public class JwtSecretMakerTest {
	
	@Test
	void generateSecretKey() {
		
		SecretKey key = Jwts.SIG.HS512.key().build();
		String encordedKey = DatatypeConverter.printHexBinary(key.getEncoded());
		System.out.printf("\n key = %s\n", encordedKey);
	}
}