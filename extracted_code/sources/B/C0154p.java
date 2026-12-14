package B;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: B.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0154p extends AbstractC0159s {

    /* renamed from: a, reason: collision with root package name */
    public float f1245a;

    /* renamed from: b, reason: collision with root package name */
    public float f1246b;

    public C0154p(float f6, float f10) {
        this.f1245a = f6;
        this.f1246b = f10;
    }

    @Override // B.AbstractC0159s
    public final float a(int i10) {
        return i10 != 0 ? i10 != 1 ? BitmapDescriptorFactory.HUE_RED : this.f1246b : this.f1245a;
    }

    @Override // B.AbstractC0159s
    public final int b() {
        return 2;
    }

    @Override // B.AbstractC0159s
    public final AbstractC0159s c() {
        return new C0154p(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
    }

    @Override // B.AbstractC0159s
    public final void d() {
        this.f1245a = BitmapDescriptorFactory.HUE_RED;
        this.f1246b = BitmapDescriptorFactory.HUE_RED;
    }

    @Override // B.AbstractC0159s
    public final void e(float f6, int i10) {
        if (i10 == 0) {
            this.f1245a = f6;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f1246b = f6;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0154p)) {
            return false;
        }
        C0154p c0154p = (C0154p) obj;
        return c0154p.f1245a == this.f1245a && c0154p.f1246b == this.f1246b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1246b) + (Float.hashCode(this.f1245a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f1245a + ", v2 = " + this.f1246b;
    }
}
