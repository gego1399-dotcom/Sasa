package nc;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public final class A1 extends w1 {
    public static final boolean E(String str) {
        String str2 = (String) AbstractC4427z.f52988t.a(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0092, code lost:
    
        if (java.lang.Math.abs(r7.hashCode() % 100) < r9.H().s()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final nc.z1 C(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.A1.C(java.lang.String):nc.z1");
    }

    public final String D(String str) {
        C4372c0 c4372c0 = this.f52883c.f52280b;
        E1.U(c4372c0);
        String O6 = c4372c0.O(str);
        if (TextUtils.isEmpty(O6)) {
            return (String) AbstractC4427z.f52984r.a(null);
        }
        Uri parse = Uri.parse((String) AbstractC4427z.f52984r.a(null));
        Uri.Builder buildUpon = parse.buildUpon();
        String authority = parse.getAuthority();
        StringBuilder sb2 = new StringBuilder(String.valueOf(O6).length() + 1 + String.valueOf(authority).length());
        sb2.append(O6);
        sb2.append(".");
        sb2.append(authority);
        buildUpon.authority(sb2.toString());
        return buildUpon.build().toString();
    }
}
