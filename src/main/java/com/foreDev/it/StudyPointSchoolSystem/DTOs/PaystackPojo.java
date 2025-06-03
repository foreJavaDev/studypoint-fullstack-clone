/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.DTOs;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 
 */

@Component
@ConfigurationProperties(prefix = "paystack") /*indicates that this class binds properties prefixed with paystack. Spring will look for properties starting with paystack (like paystack.secretKey) and bind their values to the corresponding fields in this class (secretKey and publicKey).*/
public class PaystackPojo {
	
	private String secretKey;
	private String publicKey;
	
	
	public String getSecretKey() {
		return secretKey;
	}
	public void setSecretKey(String secretKey) {
		this.secretKey = secretKey;
	}
	
	
	public String getPublicKey() {
		return publicKey;
	}
	public void setPublicKey(String publicKey) {
		this.publicKey = publicKey;
	}

}
