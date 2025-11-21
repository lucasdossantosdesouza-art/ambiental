package br.gov.ms.imasul.siriema.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MD5Util {
	
	private static final String SECRET = "sDlkVD16zIgxXPF";
	
	public static String generate(String message) {
        StringBuffer md5 = new StringBuffer();
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			md.update((message+SECRET).getBytes());
        
	        byte byteData[] = md.digest();
	        
			for (int i = 0; i < byteData.length; i++) {
				String hex = Integer.toHexString(0xff & byteData[i]);
				if (hex.length() == 1) {
					md5.append('0');
				}
				md5.append(hex);
			}
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
			throw new IllegalArgumentException("Impossível gerar hash utilizando MD5.");
		}
		
    	return md5.toString();
	}
	
	public static boolean check(String message, String md5) {
		return generate(message).equals(md5);
	}

}
