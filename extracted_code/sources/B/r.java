package B;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class r extends AbstractC0159s {

    /* renamed from: a, reason: collision with root package name */
    public float f1253a;

    /* renamed from: b, reason: collision with root package name */
    public float f1254b;

    /* renamed from: c, reason: collision with root package name */
    public float f1255c;

    /* renamed from: d, reason: collision with root package name */
    public float f1256d;

    public r(float f6, float f10, float f11, float f12) {
        this.f1253a = f6;
        this.f1254b = f10;
        this.f1255c = f11;
        this.f1256d = f12;
    }

    @Override // B.AbstractC0159s
    public final float a(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? BitmapDescriptorFactory.HUE_RED : this.f1256d : this.f1255c : this.f1254b : this.f1253a;
    }

    @Override // B.AbstractC0159s
    public final int b() {
        return 4;
    }

    @Override // B.AbstractC0159s
    public final AbstractC0159s c() {
        return new r(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
    }

    @Override // B.AbstractC0159s
    public final void d() {
        this.f1253a = BitmapDescriptorFactory.HUE_RED;
        this.f1254b = BitmapDescriptorFactory.HUE_RED;
        this.f1255c = BitmapDescriptorFactory.HUE_RED;
        this.f1256d = BitmapDescriptorFactory.HUE_RED;
    }

    @Override // B.AbstractC0159s
    public final void e(float f6, int i10) {
        if (i10 == 0) {
            this.f1253a = f6;
            return;
        }
        if (i10 == 1) {
            this.f1254b = f6;
        } else if (i10 == 2) {
            this.f1255c = f6;
        } else {
            if (i10 != 3) {
                return;
            }
            this.f1256d = f6;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return rVar.f1253a == this.f1253a && rVar.f1254b == this.f1254b && rVar.f1255c == this.f1255c && rVar.f1256d == this.f1256d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1256d) + AbstractC0032a.c(this.f1255c, AbstractC0032a.c(this.f1254b, Float.hashCode(this.f1253a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f1253a + ", v2 = " + this.f1254b + ", v3 = " + this.f1255c + ", v4 = " + this.f1256d;
    }
}
