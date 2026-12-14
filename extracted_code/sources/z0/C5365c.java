package z0;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.AbstractC4635g;

/* renamed from: z0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5365c {

    /* renamed from: e, reason: collision with root package name */
    public static final C5365c f58659e = new C5365c(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);

    /* renamed from: a, reason: collision with root package name */
    public final float f58660a;

    /* renamed from: b, reason: collision with root package name */
    public final float f58661b;

    /* renamed from: c, reason: collision with root package name */
    public final float f58662c;

    /* renamed from: d, reason: collision with root package name */
    public final float f58663d;

    public C5365c(float f6, float f10, float f11, float f12) {
        this.f58660a = f6;
        this.f58661b = f10;
        this.f58662c = f11;
        this.f58663d = f12;
    }

    public final long a() {
        float f6 = this.f58662c;
        float f10 = this.f58660a;
        float f11 = ((f6 - f10) / 2.0f) + f10;
        float f12 = this.f58663d;
        float f13 = this.f58661b;
        return (Float.floatToRawIntBits(((f12 - f13) / 2.0f) + f13) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32);
    }

    public final long b() {
        float f6 = this.f58662c - this.f58660a;
        float f10 = this.f58663d - this.f58661b;
        return (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
    }

    public final long c() {
        return (Float.floatToRawIntBits(this.f58660a) << 32) | (Float.floatToRawIntBits(this.f58661b) & 4294967295L);
    }

    public final C5365c d(C5365c c5365c) {
        return new C5365c(Math.max(this.f58660a, c5365c.f58660a), Math.max(this.f58661b, c5365c.f58661b), Math.min(this.f58662c, c5365c.f58662c), Math.min(this.f58663d, c5365c.f58663d));
    }

    public final boolean e() {
        return (this.f58660a >= this.f58662c) | (this.f58661b >= this.f58663d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5365c)) {
            return false;
        }
        C5365c c5365c = (C5365c) obj;
        return Float.compare(this.f58660a, c5365c.f58660a) == 0 && Float.compare(this.f58661b, c5365c.f58661b) == 0 && Float.compare(this.f58662c, c5365c.f58662c) == 0 && Float.compare(this.f58663d, c5365c.f58663d) == 0;
    }

    public final boolean f(C5365c c5365c) {
        return (this.f58660a < c5365c.f58662c) & (c5365c.f58660a < this.f58662c) & (this.f58661b < c5365c.f58663d) & (c5365c.f58661b < this.f58663d);
    }

    public final C5365c g(float f6, float f10) {
        return new C5365c(this.f58660a + f6, this.f58661b + f10, this.f58662c + f6, this.f58663d + f10);
    }

    public final C5365c h(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new C5365c(Float.intBitsToFloat(i10) + this.f58660a, Float.intBitsToFloat(i11) + this.f58661b, Float.intBitsToFloat(i10) + this.f58662c, Float.intBitsToFloat(i11) + this.f58663d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f58663d) + AbstractC0032a.c(this.f58662c, AbstractC0032a.c(this.f58661b, Float.hashCode(this.f58660a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + AbstractC4635g.e(this.f58660a) + ", " + AbstractC4635g.e(this.f58661b) + ", " + AbstractC4635g.e(this.f58662c) + ", " + AbstractC4635g.e(this.f58663d) + ')';
    }
}
