package dc;

import com.adjust.sdk.Constants;
import com.huawei.hms.framework.common.ContainerUtils;
import io.sentry.protocol.User;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;

/* renamed from: dc.E, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2886E {

    /* renamed from: b, reason: collision with root package name */
    public static final C2886E f41906b = new C2886E(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41907a;

    public /* synthetic */ C2886E(int i10) {
        this.f41907a = i10;
    }

    private final void a(String str) {
    }

    private final void c(String str) {
    }

    public static String d(T0 t02) {
        String sb2;
        boolean z5 = t02.f42012d;
        String str = t02.f42014f;
        if (z5) {
            sb2 = t02.f42013e;
        } else {
            String trim = !str.trim().equals("") ? str.trim() : "-1";
            StringBuilder sb3 = new StringBuilder();
            String str2 = t02.f42011c;
            if (str2 != null) {
                sb3.append(str2);
            } else {
                sb3.append(User.JsonKeys.ID);
            }
            sb3.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb3.append(e(t02.f42009a));
            sb3.append("&pv=");
            sb3.append(e(trim));
            sb3.append("&rv=5.0");
            if (t02.f42012d) {
                sb3.append("&gtm_debug=x");
            }
            sb2 = sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder(Rh.C.f(45, sb2));
        sb4.append("https://www.google-analytics.com/gtm/android?");
        sb4.append(sb2);
        return sb4.toString();
    }

    public static String e(String str) {
        try {
            return URLEncoder.encode(str, Constants.ENCODING).replaceAll("\\+", "%20");
        } catch (UnsupportedEncodingException unused) {
            String valueOf = String.valueOf(str);
            AbstractC2931r0.t(valueOf.length() != 0 ? "Cannot encode the string: ".concat(valueOf) : new String("Cannot encode the string: "));
            return "";
        }
    }

    public int b() {
        switch (this.f41907a) {
            case 1:
                return 2;
            default:
                return 3;
        }
    }
}
