package br.gov.ms.imasul.siriema.util;

import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.Locale;
import java.util.regex.Pattern;

public class Slugify {

	private static final Pattern NONLATIN = Pattern.compile("[^\\w-]");
	private static final Pattern WHITESPACE = Pattern.compile("[\\s]");

	public static String toSlug(String input, String whiteSpaceReplacement) {
		String nowhitespace = WHITESPACE.matcher(input).replaceAll(whiteSpaceReplacement);
		String normalized = Normalizer.normalize(nowhitespace, Form.NFD);
		String slug = NONLATIN.matcher(normalized).replaceAll("");
		return slug.toLowerCase(Locale.ENGLISH);
	}

	public static String toUpperSlug(String input, String whiteSpaceReplacement) {
		return toSlug(input, whiteSpaceReplacement).toUpperCase(Locale.ENGLISH);
	}
}
