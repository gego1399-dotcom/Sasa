package Fi;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x {

    /* renamed from: d, reason: collision with root package name */
    public static final x f5250d = new x("HTTP", 2, 0);

    /* renamed from: e, reason: collision with root package name */
    public static final x f5251e = new x("HTTP", 1, 1);

    /* renamed from: f, reason: collision with root package name */
    public static final x f5252f = new x("HTTP", 1, 0);

    /* renamed from: g, reason: collision with root package name */
    public static final x f5253g = new x("SPDY", 3, 0);

    /* renamed from: h, reason: collision with root package name */
    public static final x f5254h = new x("QUIC", 1, 0);

    /* renamed from: a, reason: collision with root package name */
    public final String f5255a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5256b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5257c;

    public x(String str, int i10, int i11) {
        this.f5255a = str;
        this.f5256b = i10;
        this.f5257c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.areEqual(this.f5255a, xVar.f5255a) && this.f5256b == xVar.f5256b && this.f5257c == xVar.f5257c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5257c) + A.B.e(this.f5256b, this.f5255a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.f5255a + '/' + this.f5256b + '.' + this.f5257c;
    }
}
