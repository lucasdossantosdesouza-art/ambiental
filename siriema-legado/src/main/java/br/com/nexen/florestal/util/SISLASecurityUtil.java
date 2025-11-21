package br.com.nexen.florestal.util;

import org.apache.log4j.Logger;

import sun.misc.BASE64Encoder;

@SuppressWarnings("restriction")
public class SISLASecurityUtil {

	private static final Logger logger = Logger.getLogger(SISLASecurityUtil.class);

	byte[] keyBytes = new String("Episode IV, A NEW HOPE It is a p").getBytes();

	public String encrypt(String plain) {

			BASE64Encoder encoder = new BASE64Encoder();
			String coded = new String(encoder.encode(plain.getBytes()));

			logger.debug("CIPHER TEXT: " + coded);
			coded = backToFront(coded);
			
			logger.debug("CIPHER TEXT: " + coded);
			
			return coded;
	}
	
	private String backToFront(String coded){
		String backToFront="";
		for (int i = coded.length()-1; i >= 0; i--) {
			backToFront += coded.charAt(i);
		}
		return backToFront;
	}

}
