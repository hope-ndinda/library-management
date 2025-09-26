package it.objectmethod.demo.spring.services;

import java.util.Calendar;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;

import it.objectmethod.demo.spring.models.UserObject;
import it.objectmethod.demo.spring.utils.Constants;

@Service
public class JwtService {

	public String createJWTToken(UserObject user) {
		// Set expiration to 24 hours from now
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.HOUR, 24);

		// Sign with consistent algorithm and secret key
		Algorithm algorithm = Algorithm.HMAC256(Constants.MY_SECRET_JWT_KEY);

		// Generate token with claims
		return JWT.create()
				.withClaim(Constants.AUTH_TOKEN_ID, user.getId())
				.withClaim(Constants.AUTH_TOKEN_USERNAME, user.getUsername())
				.withExpiresAt(cal.getTime())
				.sign(algorithm);
	}

	public boolean checkJWTToken(String jwtToken) {
		try {
			Algorithm algorithm = Algorithm.HMAC256(Constants.MY_SECRET_JWT_KEY);
			JWTVerifier verifier = JWT.require(algorithm).build();
			DecodedJWT decoded = verifier.verify(jwtToken);

			// Optionally log token info
			Long userId = decoded.getClaim(Constants.AUTH_TOKEN_ID).asLong();
			String username = decoded.getClaim(Constants.AUTH_TOKEN_USERNAME).asString();
			// System.out.println("Verified token for user: " + username + ", ID: " + userId);

			return true;
		} catch (Exception e) {
			System.out.println("Invalid or expired JWT token: " + e.getMessage());
			return false;
		}
	}
}
