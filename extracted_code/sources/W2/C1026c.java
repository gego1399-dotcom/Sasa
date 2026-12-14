package W2;

import hd.AbstractC3588u;
import hd.N;
import java.util.Objects;

/* renamed from: W2.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1026c {

    /* renamed from: a, reason: collision with root package name */
    public final String f17320a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17321b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17322c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17323d;

    /* renamed from: e, reason: collision with root package name */
    public final int f17324e;

    /* renamed from: f, reason: collision with root package name */
    public final String f17325f;

    /* renamed from: g, reason: collision with root package name */
    public final String f17326g;

    /* renamed from: h, reason: collision with root package name */
    public final String f17327h;

    /* renamed from: i, reason: collision with root package name */
    public final N f17328i;

    /* renamed from: j, reason: collision with root package name */
    public final C1025b f17329j;

    public C1026c(C1024a c1024a, N n, C1025b c1025b) {
        this.f17320a = c1024a.f17307a;
        this.f17321b = c1024a.f17308b;
        this.f17322c = c1024a.f17309c;
        this.f17323d = c1024a.f17310d;
        this.f17325f = c1024a.f17313g;
        this.f17326g = c1024a.f17314h;
        this.f17324e = c1024a.f17312f;
        this.f17327h = c1024a.f17315i;
        this.f17328i = n;
        this.f17329j = c1025b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1026c.class == obj.getClass()) {
            C1026c c1026c = (C1026c) obj;
            if (this.f17320a.equals(c1026c.f17320a) && this.f17321b == c1026c.f17321b && this.f17322c.equals(c1026c.f17322c) && this.f17323d == c1026c.f17323d && this.f17324e == c1026c.f17324e) {
                N n = c1026c.f17328i;
                N n3 = this.f17328i;
                n3.getClass();
                if (AbstractC3588u.f(n, n3) && this.f17329j.equals(c1026c.f17329j) && Objects.equals(this.f17325f, c1026c.f17325f) && Objects.equals(this.f17326g, c1026c.f17326g) && Objects.equals(this.f17327h, c1026c.f17327h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f17329j.hashCode() + ((this.f17328i.hashCode() + ((((Rh.C.e((Rh.C.e(217, 31, this.f17320a) + this.f17321b) * 31, 31, this.f17322c) + this.f17323d) * 31) + this.f17324e) * 31)) * 31)) * 31;
        String str = this.f17325f;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f17326g;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f17327h;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}
