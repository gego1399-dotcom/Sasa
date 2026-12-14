package ge;

import java.util.Random;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* loaded from: classes3.dex */
public abstract class h {
    static {
        new Random();
    }

    public static final String a(String str) {
        l.b(str);
        Integer g8 = k.g(str);
        if (g8 != null) {
            return g8.intValue() == Integer.MIN_VALUE ? "[MIN_NAME]" : String.valueOf(g8.intValue() - 1);
        }
        StringBuilder sb2 = new StringBuilder(str);
        if (sb2.charAt(sb2.length() - 1) == '-') {
            return sb2.length() == 1 ? String.valueOf(Integer.MAX_VALUE) : sb2.substring(0, sb2.length() - 1);
        }
        sb2.setCharAt(sb2.length() - 1, "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".charAt("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".indexOf(sb2.charAt(sb2.length() - 1)) - 1));
        sb2.append(new String(new char[786 - sb2.length()]).replace(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "z"));
        return sb2.toString();
    }

    public static final String b(String str) {
        l.b(str);
        Integer g8 = k.g(str);
        if (g8 != null) {
            return g8.intValue() == Integer.MAX_VALUE ? String.valueOf('-') : String.valueOf(g8.intValue() + 1);
        }
        StringBuilder sb2 = new StringBuilder(str);
        if (sb2.length() < 786) {
            sb2.append('-');
            return sb2.toString();
        }
        int length = sb2.length() - 1;
        while (length >= 0 && sb2.charAt(length) == 'z') {
            length--;
        }
        if (length == -1) {
            return "[MAX_KEY]";
        }
        int i10 = length + 1;
        sb2.replace(length, i10, String.valueOf("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".charAt("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".indexOf(sb2.charAt(length)) + 1)));
        return sb2.substring(0, i10);
    }
}
