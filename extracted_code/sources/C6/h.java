package C6;

import A.B;
import android.text.TextUtils;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: e, reason: collision with root package name */
    public static final Tc.e f2626e = new Tc.e(25);

    /* renamed from: a, reason: collision with root package name */
    public final Object f2627a;

    /* renamed from: b, reason: collision with root package name */
    public final g f2628b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2629c;

    /* renamed from: d, reason: collision with root package name */
    public volatile byte[] f2630d;

    public h(String str, Object obj, g gVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f2629c = str;
        this.f2627a = obj;
        this.f2628b = gVar;
    }

    public static h b(Object obj, String str) {
        return new h(str, obj, f2626e);
    }

    public final Object a() {
        return this.f2627a;
    }

    public final void c(Object obj, MessageDigest messageDigest) {
        g gVar = this.f2628b;
        if (this.f2630d == null) {
            this.f2630d = this.f2629c.getBytes(f.f2625a);
        }
        gVar.b(this.f2630d, obj, messageDigest);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f2629c.equals(((h) obj).f2629c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2629c.hashCode();
    }

    public final String toString() {
        return B.q(new StringBuilder("Option{key='"), this.f2629c, "'}");
    }
}
