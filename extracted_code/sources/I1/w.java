package i1;

import d1.C2836g;
import d1.L;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final C2836g f46637a;

    /* renamed from: b, reason: collision with root package name */
    public final long f46638b;

    /* renamed from: c, reason: collision with root package name */
    public final L f46639c;

    public w(C2836g c2836g, long j10, L l10) {
        L l11;
        this.f46637a = c2836g;
        this.f46638b = d1.D.c(c2836g.f41673b.length(), j10);
        if (l10 != null) {
            l11 = new L(d1.D.c(c2836g.f41673b.length(), l10.f41647a));
        } else {
            l11 = null;
        }
        this.f46639c = l11;
    }

    public static w a(w wVar, C2836g c2836g, long j10, int i10) {
        if ((i10 & 1) != 0) {
            c2836g = wVar.f46637a;
        }
        if ((i10 & 2) != 0) {
            j10 = wVar.f46638b;
        }
        L l10 = (i10 & 4) != 0 ? wVar.f46639c : null;
        wVar.getClass();
        return new w(c2836g, j10, l10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return L.b(this.f46638b, wVar.f46638b) && Intrinsics.areEqual(this.f46639c, wVar.f46639c) && Intrinsics.areEqual(this.f46637a, wVar.f46637a);
    }

    public final int hashCode() {
        int hashCode = this.f46637a.hashCode() * 31;
        int i10 = L.f41646c;
        int f6 = A.B.f(hashCode, 31, this.f46638b);
        L l10 = this.f46639c;
        return f6 + (l10 != null ? Long.hashCode(l10.f41647a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f46637a) + "', selection=" + ((Object) L.h(this.f46638b)) + ", composition=" + this.f46639c + ')';
    }

    public w(int i10, long j10, String str) {
        this(new C2836g((i10 & 1) != 0 ? "" : str), (i10 & 2) != 0 ? L.f41645b : j10, (L) null);
    }
}
