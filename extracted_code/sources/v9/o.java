package v9;

import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes3.dex */
public final class o {

    /* renamed from: c, reason: collision with root package name */
    public static final P9.d f56754c = new P9.d();

    /* renamed from: a, reason: collision with root package name */
    public final String f56755a;

    /* renamed from: b, reason: collision with root package name */
    public final String f56756b;

    public /* synthetic */ o(String str, String str2, int i10) {
        if (3 != (i10 & 3)) {
            AbstractC5155i0.j(i10, 3, P9.c.f12403a.getDescriptor());
            throw null;
        }
        this.f56755a = str;
        this.f56756b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f56755a, oVar.f56755a) && Intrinsics.areEqual(this.f56756b, oVar.f56756b);
    }

    public final int hashCode() {
        return this.f56756b.hashCode() + (this.f56755a.hashCode() * 31);
    }

    public final String toString() {
        return A.B.o("Header(alg=", this.f56755a, ", typ=", this.f56756b, ")");
    }

    public o() {
        this.f56755a = "none";
        this.f56756b = "JWT";
    }
}
