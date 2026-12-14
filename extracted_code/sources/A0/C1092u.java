package a0;

import o1.EnumC4473j;

/* renamed from: a0.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1092u {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC4473j f19586a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19587b;

    /* renamed from: c, reason: collision with root package name */
    public final long f19588c;

    public C1092u(EnumC4473j enumC4473j, int i10, long j10) {
        this.f19586a = enumC4473j;
        this.f19587b = i10;
        this.f19588c = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1092u)) {
            return false;
        }
        C1092u c1092u = (C1092u) obj;
        return this.f19586a == c1092u.f19586a && this.f19587b == c1092u.f19587b && this.f19588c == c1092u.f19588c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f19588c) + A.B.e(this.f19587b, this.f19586a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnchorInfo(direction=");
        sb2.append(this.f19586a);
        sb2.append(", offset=");
        sb2.append(this.f19587b);
        sb2.append(", selectableId=");
        return Rh.C.r(sb2, this.f19588c, ')');
    }
}
