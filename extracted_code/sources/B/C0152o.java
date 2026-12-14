package B;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: B.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0152o extends AbstractC0159s {

    /* renamed from: a, reason: collision with root package name */
    public float f1242a;

    public C0152o(float f6) {
        this.f1242a = f6;
    }

    @Override // B.AbstractC0159s
    public final float a(int i10) {
        return i10 == 0 ? this.f1242a : BitmapDescriptorFactory.HUE_RED;
    }

    @Override // B.AbstractC0159s
    public final int b() {
        return 1;
    }

    @Override // B.AbstractC0159s
    public final AbstractC0159s c() {
        return new C0152o(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // B.AbstractC0159s
    public final void d() {
        this.f1242a = BitmapDescriptorFactory.HUE_RED;
    }

    @Override // B.AbstractC0159s
    public final void e(float f6, int i10) {
        if (i10 == 0) {
            this.f1242a = f6;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0152o) && ((C0152o) obj).f1242a == this.f1242a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1242a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f1242a;
    }
}
