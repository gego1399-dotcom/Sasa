package q1;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;
import r1.InterfaceC4684a;

/* renamed from: q1.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4636h implements InterfaceC4633e {

    /* renamed from: a, reason: collision with root package name */
    public final float f54246a;

    /* renamed from: b, reason: collision with root package name */
    public final float f54247b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4684a f54248c;

    public C4636h(float f6, float f10, InterfaceC4684a interfaceC4684a) {
        this.f54246a = f6;
        this.f54247b = f10;
        this.f54248c = interfaceC4684a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4636h)) {
            return false;
        }
        C4636h c4636h = (C4636h) obj;
        return Float.compare(this.f54246a, c4636h.f54246a) == 0 && Float.compare(this.f54247b, c4636h.f54247b) == 0 && Intrinsics.areEqual(this.f54248c, c4636h.f54248c);
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f54247b;
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f54246a;
    }

    public final int hashCode() {
        return this.f54248c.hashCode() + AbstractC0032a.c(this.f54247b, Float.hashCode(this.f54246a) * 31, 31);
    }

    @Override // q1.InterfaceC4633e
    public final long k(float f6) {
        return w.l(this.f54248c.a(f6), 4294967296L);
    }

    @Override // q1.InterfaceC4633e
    public final float m(long j10) {
        if (x.a(v.b(j10), 4294967296L)) {
            return this.f54248c.b(v.c(j10));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f54246a + ", fontScale=" + this.f54247b + ", converter=" + this.f54248c + ')';
    }
}
