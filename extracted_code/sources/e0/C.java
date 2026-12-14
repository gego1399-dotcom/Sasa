package e0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final float f43145a;

    /* renamed from: b, reason: collision with root package name */
    public final float f43146b;

    /* renamed from: c, reason: collision with root package name */
    public final float f43147c;

    /* renamed from: d, reason: collision with root package name */
    public final float f43148d;

    /* renamed from: e, reason: collision with root package name */
    public final float f43149e;

    public C(float f6, float f10, float f11, float f12, float f13, float f14) {
        this.f43145a = f6;
        this.f43146b = f10;
        this.f43147c = f11;
        this.f43148d = f12;
        this.f43149e = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C)) {
            return false;
        }
        C c2 = (C) obj;
        return q1.i.a(this.f43145a, c2.f43145a) && q1.i.a(this.f43146b, c2.f43146b) && q1.i.a(this.f43147c, c2.f43147c) && q1.i.a(this.f43148d, c2.f43148d) && q1.i.a(this.f43149e, c2.f43149e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f43149e) + AbstractC0032a.c(this.f43148d, AbstractC0032a.c(this.f43147c, AbstractC0032a.c(this.f43146b, Float.hashCode(this.f43145a) * 31, 31), 31), 31);
    }
}
