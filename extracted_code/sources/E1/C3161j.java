package e1;

import A.AbstractC0032a;
import A.B;

/* renamed from: e1.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3161j {

    /* renamed from: a, reason: collision with root package name */
    public final int f43873a;

    /* renamed from: b, reason: collision with root package name */
    public final int f43874b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f43875c;

    public C3161j(int i10, int i11, boolean z5) {
        this.f43873a = i10;
        this.f43874b = i11;
        this.f43875c = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3161j)) {
            return false;
        }
        C3161j c3161j = (C3161j) obj;
        return this.f43873a == c3161j.f43873a && this.f43874b == c3161j.f43874b && this.f43875c == c3161j.f43875c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f43875c) + B.e(this.f43874b, Integer.hashCode(this.f43873a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BidiRun(start=");
        sb2.append(this.f43873a);
        sb2.append(", end=");
        sb2.append(this.f43874b);
        sb2.append(", isRtl=");
        return AbstractC0032a.h(sb2, this.f43875c, ')');
    }
}
