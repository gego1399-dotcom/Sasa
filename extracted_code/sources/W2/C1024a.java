package W2;

import C2.P;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import hd.N;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: W2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1024a {

    /* renamed from: a, reason: collision with root package name */
    public final String f17307a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17308b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17309c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17310d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f17311e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public int f17312f = -1;

    /* renamed from: g, reason: collision with root package name */
    public String f17313g;

    /* renamed from: h, reason: collision with root package name */
    public String f17314h;

    /* renamed from: i, reason: collision with root package name */
    public String f17315i;

    public C1024a(int i10, String str, int i11, String str2) {
        this.f17307a = str;
        this.f17308b = i10;
        this.f17309c = str2;
        this.f17310d = i11;
    }

    public static String b(int i10, int i11, int i12, String str) {
        String str2 = P.f2293a;
        Locale locale = Locale.US;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(" ");
        sb2.append(str);
        sb2.append("/");
        sb2.append(i11);
        return A.B.j(i12, "/", sb2);
    }

    public final C1026c a() {
        String b7;
        C1025b a2;
        HashMap hashMap = this.f17311e;
        try {
            if (hashMap.containsKey("rtpmap")) {
                String str = (String) hashMap.get("rtpmap");
                String str2 = P.f2293a;
                a2 = C1025b.a(str);
            } else {
                int i10 = this.f17310d;
                P4.y.k(i10 < 96);
                if (i10 == 0) {
                    b7 = b(0, JosStatusCodes.RTN_CODE_COMMON_ERROR, 1, "PCMU");
                } else if (i10 == 8) {
                    b7 = b(8, JosStatusCodes.RTN_CODE_COMMON_ERROR, 1, "PCMA");
                } else if (i10 == 10) {
                    b7 = b(10, 44100, 2, "L16");
                } else {
                    if (i10 != 11) {
                        throw new IllegalStateException(j0.f.f(i10, "Unsupported static paylod type "));
                    }
                    b7 = b(11, 44100, 1, "L16");
                }
                a2 = C1025b.a(b7);
            }
            return new C1026c(this, N.b(hashMap), a2);
        } catch (z2.F e10) {
            throw new IllegalStateException(e10);
        }
    }
}
