package a0;

import A.AbstractC0032a;
import A0.C0076u;

/* loaded from: classes3.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f19529a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19530b;

    public c0(long j10, long j11) {
        this.f19529a = j10;
        this.f19530b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return C0076u.c(this.f19529a, c0Var.f19529a) && C0076u.c(this.f19530b, c0Var.f19530b);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f19530b) + (Long.hashCode(this.f19529a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionColors(selectionHandleColor=");
        AbstractC0032a.l(this.f19529a, ", selectionBackgroundColor=", sb2);
        sb2.append((Object) C0076u.i(this.f19530b));
        sb2.append(')');
        return sb2.toString();
    }
}
