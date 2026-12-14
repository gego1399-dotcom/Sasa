package B;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: B.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0156q extends AbstractC0159s {

    /* renamed from: a, reason: collision with root package name */
    public float f1249a;

    /* renamed from: b, reason: collision with root package name */
    public float f1250b;

    /* renamed from: c, reason: collision with root package name */
    public float f1251c;

    public C0156q(float f6, float f10, float f11) {
        this.f1249a = f6;
        this.f1250b = f10;
        this.f1251c = f11;
    }

    @Override // B.AbstractC0159s
    public final float a(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? BitmapDescriptorFactory.HUE_RED : this.f1251c : this.f1250b : this.f1249a;
    }

    @Override // B.AbstractC0159s
    public final int b() {
        return 3;
    }

    @Override // B.AbstractC0159s
    public final AbstractC0159s c() {
        return new C0156q(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
    }

    @Override // B.AbstractC0159s
    public final void d() {
        this.f1249a = BitmapDescriptorFactory.HUE_RED;
        this.f1250b = BitmapDescriptorFactory.HUE_RED;
        this.f1251c = BitmapDescriptorFactory.HUE_RED;
    }

    @Override // B.AbstractC0159s
    public final void e(float f6, int i10) {
        if (i10 == 0) {
            this.f1249a = f6;
        } else if (i10 == 1) {
            this.f1250b = f6;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f1251c = f6;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0156q)) {
            return false;
        }
        C0156q c0156q = (C0156q) obj;
        return c0156q.f1249a == this.f1249a && c0156q.f1250b == this.f1250b && c0156q.f1251c == this.f1251c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1251c) + AbstractC0032a.c(this.f1250b, Float.hashCode(this.f1249a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f1249a + ", v2 = " + this.f1250b + ", v3 = " + this.f1251c;
    }
}
