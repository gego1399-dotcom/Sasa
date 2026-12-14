package o1;

import A.AbstractC0032a;
import A0.AbstractC0073q;
import A0.C0076u;
import A0.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: o1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4465b implements o {

    /* renamed from: a, reason: collision with root package name */
    public final O f53320a;

    /* renamed from: b, reason: collision with root package name */
    public final float f53321b;

    public C4465b(O o3, float f6) {
        this.f53320a = o3;
        this.f53321b = f6;
    }

    @Override // o1.o
    public final long a() {
        int i10 = C0076u.f327i;
        return C0076u.f326h;
    }

    @Override // o1.o
    public final AbstractC0073q b() {
        return this.f53320a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4465b)) {
            return false;
        }
        C4465b c4465b = (C4465b) obj;
        return Intrinsics.areEqual(this.f53320a, c4465b.f53320a) && Float.compare(this.f53321b, c4465b.f53321b) == 0;
    }

    @Override // o1.o
    public final float getAlpha() {
        return this.f53321b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f53321b) + (this.f53320a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BrushStyle(value=");
        sb2.append(this.f53320a);
        sb2.append(", alpha=");
        return AbstractC0032a.g(sb2, this.f53321b, ')');
    }
}
