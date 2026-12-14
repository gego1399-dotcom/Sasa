package i1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: g, reason: collision with root package name */
    public static final k f46611g = new k(false, 0, true, 1, 1, k1.b.f50307c);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f46612a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46613b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f46614c;

    /* renamed from: d, reason: collision with root package name */
    public final int f46615d;

    /* renamed from: e, reason: collision with root package name */
    public final int f46616e;

    /* renamed from: f, reason: collision with root package name */
    public final k1.b f46617f;

    public k(boolean z5, int i10, boolean z6, int i11, int i12, k1.b bVar) {
        this.f46612a = z5;
        this.f46613b = i10;
        this.f46614c = z6;
        this.f46615d = i11;
        this.f46616e = i12;
        this.f46617f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f46612a == kVar.f46612a && this.f46613b == kVar.f46613b && this.f46614c == kVar.f46614c && this.f46615d == kVar.f46615d && this.f46616e == kVar.f46616e && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f46617f, kVar.f46617f);
    }

    public final int hashCode() {
        return this.f46617f.f50308a.hashCode() + A.B.e(this.f46616e, A.B.e(this.f46615d, A.B.h(A.B.e(this.f46613b, Boolean.hashCode(this.f46612a) * 31, 31), 31, this.f46614c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f46612a + ", capitalization=" + ((Object) l.a(this.f46613b)) + ", autoCorrect=" + this.f46614c + ", keyboardType=" + ((Object) m.a(this.f46615d)) + ", imeAction=" + ((Object) j.a(this.f46616e)) + ", platformImeOptions=null, hintLocales=" + this.f46617f + ')';
    }
}
