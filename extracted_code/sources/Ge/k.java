package ge;

import Rh.C;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.adjust.sdk.Constants;
import de.C2957h;
import de.q;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import tc.C4874j;

/* loaded from: classes3.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f45331a = "0123456789abcdef".toCharArray();

    public static String a(double d7) {
        StringBuilder sb2 = new StringBuilder(16);
        long doubleToLongBits = Double.doubleToLongBits(d7);
        for (int i10 = 7; i10 >= 0; i10--) {
            int i11 = (int) ((doubleToLongBits >>> (i10 * 8)) & 255);
            char[] cArr = f45331a;
            sb2.append(cArr[(i11 >> 4) & 15]);
            sb2.append(cArr[i11 & 15]);
        }
        return sb2.toString();
    }

    public static void b(String str, boolean z5) {
        if (z5) {
            return;
        }
        Log.w("FirebaseDatabase", "Assertion failed: " + str);
    }

    public static void c(boolean z5) {
        b("", z5);
    }

    public static f d(String str) {
        String str2;
        try {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            if (scheme == null) {
                throw new IllegalArgumentException("Database URL does not specify a URL scheme");
            }
            String host = parse.getHost();
            if (host == null) {
                throw new IllegalArgumentException("Database URL does not specify a valid host");
            }
            String queryParameter = parse.getQueryParameter("ns");
            if (queryParameter == null) {
                queryParameter = host.split("\\.", -1)[0].toLowerCase(Locale.US);
            }
            q qVar = new q();
            qVar.f42441a = host.toLowerCase(Locale.US);
            int port = parse.getPort();
            if (port != -1) {
                qVar.f42442b = scheme.equals(Constants.SCHEME) || scheme.equals("wss");
                qVar.f42441a += ":" + port;
            } else {
                qVar.f42442b = true;
            }
            qVar.f42443c = queryParameter;
            int indexOf = str.indexOf("//");
            if (indexOf == -1) {
                throw new Yd.d("Firebase Database URL is missing URL scheme");
            }
            String substring = str.substring(indexOf + 2);
            int indexOf2 = substring.indexOf("/");
            if (indexOf2 != -1) {
                int indexOf3 = substring.indexOf("?");
                str2 = indexOf3 != -1 ? substring.substring(indexOf2 + 1, indexOf3) : substring.substring(indexOf2 + 1);
            } else {
                str2 = "";
            }
            String replace = str2.replace("+", " ");
            l.d(replace);
            f fVar = new f();
            fVar.f45326b = new C2957h(replace);
            fVar.f45325a = qVar;
            return fVar;
        } catch (Exception e10) {
            throw new Yd.d(C.p("Invalid Firebase Database url specified: ", str), e10);
        }
    }

    public static String e(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes(Constants.ENCODING));
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 encoding is required for Firebase Database to run!");
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException("Missing SHA-1 MessageDigest provider.", e10);
        }
    }

    public static String f(String str) {
        String replace = str.indexOf(92) != -1 ? str.replace("\\", "\\\\") : str;
        if (str.indexOf(34) != -1) {
            replace = replace.replace("\"", "\\\"");
        }
        return C.i('\"', "\"", replace);
    }

    public static Integer g(String str) {
        boolean z5;
        if (str.length() > 11 || str.length() == 0) {
            return null;
        }
        int i10 = 0;
        if (str.charAt(0) == '-') {
            z5 = true;
            if (str.length() == 1) {
                return null;
            }
            i10 = 1;
        } else {
            z5 = false;
        }
        long j10 = 0;
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (charAt < '0' || charAt > '9') {
                return null;
            }
            j10 = (j10 * 10) + (charAt - '0');
            i10++;
        }
        if (!z5) {
            if (j10 > 2147483647L) {
                return null;
            }
            return Integer.valueOf((int) j10);
        }
        long j11 = -j10;
        if (j11 < -2147483648L) {
            return null;
        }
        return Integer.valueOf((int) j11);
    }

    public static e h() {
        C4874j c4874j = new C4874j();
        return new e(c4874j.f55147a, new j(c4874j));
    }
}
