package com.egen.hsms.common.utill.common;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.UUID;

public class RandomStringGenerator {
	private static SecureRandom random = new SecureRandom();

	public static String nextSessionId() {
		return new BigInteger(130, random).toString(32).toUpperCase();
	}

	public static String uid(Object id) {
		return new StringBuffer()
				.append(UUID.randomUUID())
				.append("-")
				.append(id).toString();
	}
}
