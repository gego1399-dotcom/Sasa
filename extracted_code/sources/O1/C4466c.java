package o1;

import A0.AbstractC0073q;
import A0.C0076u;

/* renamed from: o1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4466c implements o {

    /* renamed from: a, reason: collision with root package name */
    public final long f53322a;

    public C4466c(long j10) {
        this.f53322a = j10;
        if (j10 != 16) {
            return;
        }
        j1.a.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // o1.o
    public final long a() {
        return this.f53322a;
    }

    @Override // o1.o
    public final AbstractC0073q b() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4466c) && C0076u.c(this.f53322a, ((C4466c) obj).f53322a);
    }

    @Override // o1.o
    public final float getAlpha() {
        return C0076u.d(this.f53322a);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f53322a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C0076u.i(this.f53322a)) + ')';
    }
}
