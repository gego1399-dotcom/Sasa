package o1;

import A.B;

/* renamed from: o1.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4472i {

    /* renamed from: c, reason: collision with root package name */
    public static final C4472i f53332c = new C4472i(C4469f.f53328c, 17);

    /* renamed from: a, reason: collision with root package name */
    public final float f53333a;

    /* renamed from: b, reason: collision with root package name */
    public final int f53334b;

    public C4472i(float f6, int i10) {
        this.f53333a = f6;
        this.f53334b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4472i)) {
            return false;
        }
        C4472i c4472i = (C4472i) obj;
        float f6 = c4472i.f53333a;
        float f10 = C4469f.f53327b;
        return Float.compare(this.f53333a, f6) == 0 && this.f53334b == c4472i.f53334b;
    }

    public final int hashCode() {
        float f6 = C4469f.f53327b;
        return Integer.hashCode(0) + B.e(this.f53334b, Float.hashCode(this.f53333a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LineHeightStyle(alignment=");
        sb2.append((Object) C4469f.b(this.f53333a));
        sb2.append(", trim=");
        int i10 = this.f53334b;
        sb2.append((Object) (i10 == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i10 == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i10 == 17 ? "LineHeightStyle.Trim.Both" : i10 == 0 ? "LineHeightStyle.Trim.None" : "Invalid"));
        sb2.append(",mode=Mode(value=0))");
        return sb2.toString();
    }
}
