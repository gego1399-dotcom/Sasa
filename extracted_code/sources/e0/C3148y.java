package e0;

import A.AbstractC0032a;

/* renamed from: e0.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3148y {

    /* renamed from: a, reason: collision with root package name */
    public final float f43803a;

    /* renamed from: b, reason: collision with root package name */
    public final float f43804b;

    /* renamed from: c, reason: collision with root package name */
    public final float f43805c;

    /* renamed from: d, reason: collision with root package name */
    public final float f43806d;

    /* renamed from: e, reason: collision with root package name */
    public final float f43807e;

    public C3148y(float f6, float f10, float f11, float f12, float f13) {
        this.f43803a = f6;
        this.f43804b = f10;
        this.f43805c = f11;
        this.f43806d = f12;
        this.f43807e = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3148y)) {
            return false;
        }
        C3148y c3148y = (C3148y) obj;
        return q1.i.a(this.f43803a, c3148y.f43803a) && q1.i.a(this.f43804b, c3148y.f43804b) && q1.i.a(this.f43805c, c3148y.f43805c) && q1.i.a(this.f43806d, c3148y.f43806d) && q1.i.a(this.f43807e, c3148y.f43807e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f43807e) + AbstractC0032a.c(this.f43806d, AbstractC0032a.c(this.f43805c, AbstractC0032a.c(this.f43804b, Float.hashCode(this.f43803a) * 31, 31), 31), 31);
    }
}
