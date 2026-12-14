package z2;

import android.net.Uri;
import java.util.List;
import java.util.Objects;

/* renamed from: z2.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5395v {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f58964a;

    /* renamed from: b, reason: collision with root package name */
    public final String f58965b;

    /* renamed from: c, reason: collision with root package name */
    public final List f58966c;

    /* renamed from: d, reason: collision with root package name */
    public final String f58967d;

    /* renamed from: e, reason: collision with root package name */
    public final hd.J f58968e;

    /* renamed from: f, reason: collision with root package name */
    public final long f58969f;

    static {
        j0.f.q(0, 1, 2, 3, 4);
        C2.P.L(5);
        C2.P.L(6);
        C2.P.L(7);
    }

    public C5395v(Uri uri, String str, q1.w wVar, List list, String str2, hd.J j10, long j11) {
        this.f58964a = uri;
        this.f58965b = E.p(str);
        this.f58966c = list;
        this.f58967d = str2;
        this.f58968e = j10;
        hd.E z5 = hd.J.z();
        for (int i10 = 0; i10 < j10.size(); i10++) {
            z5.b(Z.a(((C5397x) j10.get(i10)).a()));
        }
        z5.g();
        this.f58969f = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5395v)) {
            return false;
        }
        C5395v c5395v = (C5395v) obj;
        return this.f58964a.equals(c5395v.f58964a) && Objects.equals(this.f58965b, c5395v.f58965b) && Objects.equals(null, null) && this.f58966c.equals(c5395v.f58966c) && Objects.equals(this.f58967d, c5395v.f58967d) && this.f58968e.equals(c5395v.f58968e) && this.f58969f == c5395v.f58969f;
    }

    public final int hashCode() {
        int hashCode = this.f58964a.hashCode() * 31;
        String str = this.f58965b;
        int hashCode2 = (this.f58966c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 29791)) * 31;
        return (int) (((this.f58968e.hashCode() + ((hashCode2 + (this.f58967d != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.f58969f);
    }
}
