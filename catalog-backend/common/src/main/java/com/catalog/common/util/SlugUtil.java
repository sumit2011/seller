package com.catalog.common.util;

import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Utility class for generating URL-friendly slugs
 */
@Component
public class SlugUtil {

    private static final Pattern NON_LATIN = Pattern.compile("[^\\w-]");
    private static final Pattern WHITESPACE = Pattern.compile("[\\s]");
    private static final Pattern EDGES_DASHES = Pattern.compile("(^-|-$)");

    /**
     * Convert a string to a URL-friendly slug
     */
    public String toSlug(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "";
        }

        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        String slug = WHITESPACE.matcher(normalized).replaceAll("-");
        slug = NON_LATIN.matcher(slug).replaceAll("");
        slug = slug.toLowerCase(Locale.ENGLISH);
        slug = EDGES_DASHES.matcher(slug).replaceAll("");

        return slug;
    }

    /**
     * Generate a unique slug by appending a number if needed
     */
    public String generateUniqueSlug(String baseSlug, boolean exists, int counter) {
        if (!exists) {
            return baseSlug;
        }
        return baseSlug + "-" + counter;
    }
}
