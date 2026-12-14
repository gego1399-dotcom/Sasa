package W2;

import hd.AbstractC3588u;
import hd.N;
import hd.q0;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f17373a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17374b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.common.b f17375c;

    /* renamed from: d, reason: collision with root package name */
    public final N f17376d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17377e;

    public l(androidx.media3.common.b bVar, int i10, int i11, q0 q0Var, String str) {
        this.f17373a = i10;
        this.f17374b = i11;
        this.f17375c = bVar;
        this.f17376d = N.b(q0Var);
        this.f17377e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f17373a == lVar.f17373a && this.f17374b == lVar.f17374b && this.f17375c.equals(lVar.f17375c)) {
                N n = lVar.f17376d;
                N n3 = this.f17376d;
                n3.getClass();
                if (AbstractC3588u.f(n, n3) && this.f17377e.equals(lVar.f17377e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17377e.hashCode() + ((this.f17376d.hashCode() + ((this.f17375c.hashCode() + ((((217 + this.f17373a) * 31) + this.f17374b) * 31)) * 31)) * 31);
    }
}
