package aa;

import A.B;
import A0.C0076u;
import A0.Q;
import j0.f;
import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4837r;

/* renamed from: aa.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1137c {

    /* renamed from: a, reason: collision with root package name */
    public final long f19876a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19877b;

    /* renamed from: c, reason: collision with root package name */
    public final long f19878c;

    /* renamed from: d, reason: collision with root package name */
    public final long f19879d;

    /* renamed from: e, reason: collision with root package name */
    public final long f19880e;

    /* renamed from: f, reason: collision with root package name */
    public final C1138d f19881f;

    /* renamed from: g, reason: collision with root package name */
    public final Q f19882g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC4837r f19883h;

    public C1137c(long j10, long j11, long j12, long j13, long j14, C1138d textStyle, Q shape, InterfaceC4837r modifier) {
        Intrinsics.d(textStyle, "textStyle");
        Intrinsics.d(shape, "shape");
        Intrinsics.d(modifier, "modifier");
        this.f19876a = j10;
        this.f19877b = j11;
        this.f19878c = j12;
        this.f19879d = j13;
        this.f19880e = j14;
        this.f19881f = textStyle;
        this.f19882g = shape;
        this.f19883h = modifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137c)) {
            return false;
        }
        C1137c c1137c = (C1137c) obj;
        return C0076u.c(this.f19876a, c1137c.f19876a) && C0076u.c(this.f19877b, c1137c.f19877b) && C0076u.c(this.f19878c, c1137c.f19878c) && C0076u.c(this.f19879d, c1137c.f19879d) && C0076u.c(this.f19880e, c1137c.f19880e) && Intrinsics.areEqual(this.f19881f, c1137c.f19881f) && Intrinsics.areEqual(this.f19882g, c1137c.f19882g) && Intrinsics.areEqual(this.f19883h, c1137c.f19883h);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return this.f19883h.hashCode() + ((this.f19882g.hashCode() + ((this.f19881f.hashCode() + B.f(B.f(B.f(B.f(Long.hashCode(this.f19876a) * 31, 31, this.f19877b), 31, this.f19878c), 31, this.f19879d), 31, this.f19880e)) * 31)) * 31);
    }

    public final String toString() {
        String i10 = C0076u.i(this.f19876a);
        String i11 = C0076u.i(this.f19877b);
        String i12 = C0076u.i(this.f19878c);
        String i13 = C0076u.i(this.f19879d);
        String i14 = C0076u.i(this.f19880e);
        StringBuilder p10 = f.p("InternalButtonViewStyle(containerColor=", i10, ", disabledContainerColor=", i11, ", successContainerColor=");
        B.z(p10, i12, ", contentColor=", i13, ", disabledContentColor=");
        p10.append(i14);
        p10.append(", textStyle=");
        p10.append(this.f19881f);
        p10.append(", shape=");
        p10.append(this.f19882g);
        p10.append(", modifier=");
        p10.append(this.f19883h);
        p10.append(")");
        return p10.toString();
    }
}
