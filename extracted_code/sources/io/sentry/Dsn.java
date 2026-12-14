package io.sentry;

import com.adjust.sdk.Constants;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class Dsn {

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f47765e = Pattern.compile("^o(\\d+)\\.");

    /* renamed from: a, reason: collision with root package name */
    public final String f47766a;

    /* renamed from: b, reason: collision with root package name */
    public final String f47767b;

    /* renamed from: c, reason: collision with root package name */
    public final URI f47768c;

    /* renamed from: d, reason: collision with root package name */
    public final String f47769d;

    public Dsn(String str) {
        int parseInt;
        io.sentry.util.a.p(str, "The DSN is required.");
        String trim = str.trim();
        if (trim.isEmpty()) {
            throw new IllegalArgumentException("The DSN is empty.");
        }
        try {
            int indexOf = trim.indexOf("://");
            if (indexOf < 0) {
                throw new IllegalArgumentException("Invalid DSN: Missing scheme.");
            }
            String substring = trim.substring(0, indexOf);
            if (!"http".equalsIgnoreCase(substring) && !Constants.SCHEME.equalsIgnoreCase(substring)) {
                throw new IllegalArgumentException("Invalid DSN: Invalid scheme '" + substring + "'.");
            }
            int i10 = indexOf + 3;
            int indexOf2 = trim.indexOf(64, i10);
            if (indexOf2 < 0) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            String substring2 = trim.substring(i10, indexOf2);
            int indexOf3 = substring2.indexOf(58);
            String substring3 = indexOf3 < 0 ? substring2 : substring2.substring(0, indexOf3);
            this.f47767b = substring3;
            this.f47766a = indexOf3 < 0 ? null : substring2.substring(indexOf3 + 1);
            if (substring3.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            int i11 = indexOf2 + 1;
            int indexOf4 = trim.indexOf(63, i11);
            int indexOf5 = trim.indexOf(35, i11);
            if (indexOf5 >= 0 && (indexOf4 < 0 || indexOf5 < indexOf4)) {
                indexOf4 = indexOf5;
            }
            String substring4 = indexOf4 < 0 ? trim.substring(i11) : trim.substring(i11, indexOf4);
            int indexOf6 = substring4.indexOf(47);
            if (indexOf6 < 0) {
                throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
            }
            String substring5 = substring4.substring(0, indexOf6);
            int indexOf7 = substring5.startsWith("[") ? substring5.indexOf(58, substring5.indexOf(93)) : substring5.indexOf(58);
            String substring6 = indexOf7 < 0 ? substring5 : substring5.substring(0, indexOf7);
            if (indexOf7 < 0) {
                parseInt = -1;
            } else {
                String substring7 = substring5.substring(indexOf7 + 1);
                try {
                    parseInt = Integer.parseInt(substring7);
                } catch (NumberFormatException e10) {
                    throw new IllegalArgumentException("Invalid DSN: Invalid port '" + substring7 + "'.", e10);
                }
            }
            int i12 = parseInt;
            String substring8 = substring4.substring(indexOf6);
            if (substring8.contains("//")) {
                StringBuilder sb2 = new StringBuilder(substring8.length());
                char c2 = 0;
                for (int i13 = 0; i13 < substring8.length(); i13++) {
                    char charAt = substring8.charAt(i13);
                    if (charAt != '/' || c2 != '/') {
                        sb2.append(charAt);
                        c2 = charAt;
                    }
                }
                substring8 = sb2.toString();
            }
            substring8 = substring8.endsWith("/") ? substring8.substring(0, substring8.length() - 1) : substring8;
            int lastIndexOf = substring8.lastIndexOf(47) + 1;
            String substring9 = substring8.substring(0, lastIndexOf);
            if (!substring9.endsWith("/")) {
                substring9 = substring9.concat("/");
            }
            String substring10 = substring8.substring(lastIndexOf);
            if (substring10.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
            }
            String str2 = substring6;
            this.f47768c = new URI(substring, null, str2, i12, substring9 + "api/" + substring10, null, null);
            Matcher matcher = f47765e.matcher(str2);
            this.f47769d = matcher.find() ? matcher.group(1) : null;
        } catch (URISyntaxException e11) {
            throw new IllegalArgumentException("Invalid DSN: " + e11.getMessage(), e11);
        }
    }
}
