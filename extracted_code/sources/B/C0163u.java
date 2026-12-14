package B;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: B.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0163u implements InterfaceC0171y {

    /* renamed from: a, reason: collision with root package name */
    public final float f1287a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1288b;

    /* renamed from: c, reason: collision with root package name */
    public final float f1289c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1290d;

    /* renamed from: e, reason: collision with root package name */
    public final float f1291e;

    /* renamed from: f, reason: collision with root package name */
    public final float f1292f;

    public C0163u(float f6, float f10, float f11, float f12) {
        int i10;
        this.f1287a = f6;
        this.f1288b = f10;
        this.f1289c = f11;
        this.f1290d = f12;
        if (!((Float.isNaN(f6) || Float.isNaN(f10) || Float.isNaN(f11) || Float.isNaN(f12)) ? false : true)) {
            X.a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f6 + ", " + f10 + ", " + f11 + ", " + f12 + '.');
        }
        float[] fArr = new float[5];
        float f13 = (f10 - BitmapDescriptorFactory.HUE_RED) * 3.0f;
        float f14 = (f12 - f10) * 3.0f;
        float f15 = (1.0f - f12) * 3.0f;
        double d7 = f13;
        double d8 = f14;
        double d10 = f15;
        double d11 = d8 * 2.0d;
        double d12 = (d7 - d11) + d10;
        if (d12 == 0.0d) {
            i10 = d8 == d10 ? 0 : A0.M.E((float) ((d11 - d10) / (d11 - (d10 * 2.0d))), fArr, 0);
        } else {
            double d13 = -Math.sqrt((d8 * d8) - (d10 * d7));
            double d14 = (-d7) + d8;
            int E10 = A0.M.E((float) ((-(d13 + d14)) / d12), fArr, 0);
            int E11 = A0.M.E((float) ((d13 - d14) / d12), fArr, E10) + E10;
            if (E11 > 1) {
                float f16 = fArr[0];
                float f17 = fArr[1];
                if (f16 > f17) {
                    fArr[0] = f17;
                    fArr[1] = f16;
                } else if (f16 == f17) {
                    i10 = E11 - 1;
                }
            }
            i10 = E11;
        }
        float f18 = (f14 - f13) * 2.0f;
        int E12 = A0.M.E((-f18) / (((f15 - f14) * 2.0f) - f18), fArr, i10) + i10;
        float min = Math.min(BitmapDescriptorFactory.HUE_RED, 1.0f);
        float max = Math.max(BitmapDescriptorFactory.HUE_RED, 1.0f);
        for (int i11 = 0; i11 < E12; i11++) {
            float f19 = fArr[i11];
            float f20 = (((((((((f10 - f12) * 3.0f) + 1.0f) - BitmapDescriptorFactory.HUE_RED) * f19) + (((f12 - (f10 * 2.0f)) + BitmapDescriptorFactory.HUE_RED) * 3.0f)) * f19) + f13) * f19) + BitmapDescriptorFactory.HUE_RED;
            min = Math.min(min, f20);
            max = Math.max(max, f20);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
        this.f1291e = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
        this.f1292f = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0206, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0236, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0092, code lost:
    
        r15 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e5, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bb, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0261  */
    @Override // B.InterfaceC0171y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(float r27) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0163u.a(float):float");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0163u)) {
            return false;
        }
        C0163u c0163u = (C0163u) obj;
        return this.f1287a == c0163u.f1287a && this.f1288b == c0163u.f1288b && this.f1289c == c0163u.f1289c && this.f1290d == c0163u.f1290d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1290d) + AbstractC0032a.c(this.f1289c, AbstractC0032a.c(this.f1288b, Float.hashCode(this.f1287a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CubicBezierEasing(a=");
        sb2.append(this.f1287a);
        sb2.append(", b=");
        sb2.append(this.f1288b);
        sb2.append(", c=");
        sb2.append(this.f1289c);
        sb2.append(", d=");
        return AbstractC0032a.g(sb2, this.f1290d, ')');
    }
}
