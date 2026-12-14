package R8;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes3.dex */
public final class c {
    public static final b Companion = new b();

    /* renamed from: a, reason: collision with root package name */
    public final String f13787a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13788b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13789c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13790d;

    public c(int i10, int i11, String str, String str2, String str3) {
        if (7 != (i10 & 7)) {
            AbstractC5155i0.j(i10, 7, a.f13786a.getDescriptor());
            throw null;
        }
        this.f13787a = str;
        this.f13788b = str2;
        this.f13789c = i11;
        if ((i10 & 8) == 0) {
            this.f13790d = "hint";
        } else {
            this.f13790d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f13787a, cVar.f13787a) && Intrinsics.areEqual(this.f13788b, cVar.f13788b) && this.f13789c == cVar.f13789c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13789c) + C.e(this.f13787a.hashCode() * 31, 31, this.f13788b);
    }

    public final String toString() {
        return C.k(this.f13789c, ")", j0.f.p("Hint(merchant=", this.f13787a, ", hint=", this.f13788b, ", ordinal="));
    }

    public c(String str, String hint, int i10) {
        Intrinsics.d(hint, "hint");
        this.f13787a = str;
        this.f13788b = hint;
        this.f13789c = i10;
        this.f13790d = "hint";
    }
}
