package W2;

import A0.C0065i;
import C2.P;
import F.S0;
import android.net.Uri;
import hd.l0;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f17254a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f17255b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f17256c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f17257d = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f17258e = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f17259f = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");

    /* renamed from: g, reason: collision with root package name */
    public static final String f17260g = new String(new byte[]{10});

    /* renamed from: h, reason: collision with root package name */
    public static final String f17261h = new String(new byte[]{13, 10});

    public static int a(String str) {
        str.getClass();
        switch (str) {
            case "RECORD":
                return 8;
            case "TEARDOWN":
                return 12;
            case "GET_PARAMETER":
                return 3;
            case "OPTIONS":
                return 4;
            case "PLAY_NOTIFY":
                return 7;
            case "PLAY":
                return 6;
            case "REDIRECT":
                return 9;
            case "SET_PARAMETER":
                return 11;
            case "PAUSE":
                return 5;
            case "SETUP":
                return 10;
            case "ANNOUNCE":
                return 1;
            case "DESCRIBE":
                return 2;
            default:
                return 0;
        }
    }

    public static l0 b(String str) {
        if (str == null) {
            hd.F f6 = hd.J.f46228b;
            return l0.f46302e;
        }
        Vb.c.i(4, "initialCapacity");
        Object[] objArr = new Object[4];
        String str2 = P.f2293a;
        int i10 = 0;
        for (String str3 : str.split(",\\s?", -1)) {
            int a2 = a(str3);
            if (a2 != 0) {
                Integer valueOf = Integer.valueOf(a2);
                int i11 = i10 + 1;
                int f10 = hd.B.f(objArr.length, i11);
                if (f10 > objArr.length) {
                    objArr = Arrays.copyOf(objArr, f10);
                }
                objArr[i10] = valueOf;
                i10 = i11;
            }
        }
        return hd.J.y(i10, objArr);
    }

    public static S0 c(String str) {
        long parseInt;
        Matcher matcher = f17257d.matcher(str);
        if (!matcher.matches()) {
            throw z2.F.b(str, null);
        }
        String group = matcher.group(1);
        group.getClass();
        if (matcher.group(2) != null) {
            try {
                parseInt = Integer.parseInt(r0) * 1000;
            } catch (NumberFormatException e10) {
                throw z2.F.b(str, e10);
            }
        } else {
            parseInt = 60000;
        }
        return new S0(group, parseInt, 3);
    }

    public static M2.u d(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(":")) {
            return null;
        }
        String str = P.f2293a;
        String[] split = userInfo.split(":", 2);
        return new M2.u(split[0], split[1], 1);
    }

    public static C0065i e(String str) {
        Matcher matcher = f17258e.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            group.getClass();
            String group2 = matcher.group(3);
            group2.getClass();
            String group3 = matcher.group(4);
            return new C0065i(group, 2, group2, group3 != null ? group3 : "");
        }
        Matcher matcher2 = f17259f.matcher(str);
        if (matcher2.matches()) {
            String group4 = matcher2.group(1);
            group4.getClass();
            return new C0065i(group4, 1, "", "");
        }
        throw z2.F.b("Invalid WWW-Authenticate header " + str, null);
    }

    public static l0 f(C c2) {
        P4.y.k(c2.f17264c.b("CSeq") != null);
        hd.E e10 = new hd.E(4);
        Object[] objArr = {g(c2.f17263b), c2.f17262a, "RTSP/1.0"};
        String str = P.f2293a;
        e10.b(String.format(Locale.US, "%s %s %s", objArr));
        hd.K k10 = c2.f17264c.f17408a;
        cc.i it = k10.f46229d.keySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            hd.J g8 = k10.g(str2);
            for (int i10 = 0; i10 < g8.size(); i10++) {
                e10.b(String.format(Locale.US, "%s: %s", str2, g8.get(i10)));
            }
        }
        e10.b("");
        e10.b(c2.f17265d);
        return e10.g();
    }

    public static String g(int i10) {
        switch (i10) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }
}
