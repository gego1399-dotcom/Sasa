package E;

import A.AbstractC0032a;
import A.B;
import A0.C0076u;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f3600a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3601b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3602c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3603d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3604e;

    public c(long j10, long j11, long j12, long j13, long j14) {
        this.f3600a = j10;
        this.f3601b = j11;
        this.f3602c = j12;
        this.f3603d = j13;
        this.f3604e = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return C0076u.c(this.f3600a, cVar.f3600a) && C0076u.c(this.f3601b, cVar.f3601b) && C0076u.c(this.f3602c, cVar.f3602c) && C0076u.c(this.f3603d, cVar.f3603d) && C0076u.c(this.f3604e, cVar.f3604e);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f3604e) + B.f(B.f(B.f(Long.hashCode(this.f3600a) * 31, 31, this.f3601b), 31, this.f3602c), 31, this.f3603d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ContextMenuColors(backgroundColor=");
        AbstractC0032a.l(this.f3600a, ", textColor=", sb2);
        AbstractC0032a.l(this.f3601b, ", iconColor=", sb2);
        AbstractC0032a.l(this.f3602c, ", disabledTextColor=", sb2);
        AbstractC0032a.l(this.f3603d, ", disabledIconColor=", sb2);
        sb2.append((Object) C0076u.i(this.f3604e));
        sb2.append(')');
        return sb2.toString();
    }
}
