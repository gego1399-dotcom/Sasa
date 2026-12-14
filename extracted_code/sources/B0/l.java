package B0;

import A0.M;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class l extends c {

    /* renamed from: d, reason: collision with root package name */
    public static final float[] f1373d;

    /* renamed from: e, reason: collision with root package name */
    public static final float[] f1374e;

    /* renamed from: f, reason: collision with root package name */
    public static final float[] f1375f;

    /* renamed from: g, reason: collision with root package name */
    public static final float[] f1376g;

    static {
        float[] g8 = j.g(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, j.c(a.f1327b.f1328a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f1373d = g8;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f1374e = fArr;
        f1375f = j.f(g8);
        f1376g = j.f(fArr);
    }

    @Override // B0.c
    public final float a(int i10) {
        return i10 == 0 ? 1.0f : 0.5f;
    }

    @Override // B0.c
    public final float b(int i10) {
        if (i10 == 0) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        return -0.5f;
    }

    @Override // B0.c
    public final long d(float f6, float f10, float f11) {
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            f6 = 0.0f;
        }
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        if (f10 < -0.5f) {
            f10 = -0.5f;
        }
        if (f10 > 0.5f) {
            f10 = 0.5f;
        }
        if (f11 < -0.5f) {
            f11 = -0.5f;
        }
        float f12 = f11 <= 0.5f ? f11 : 0.5f;
        float[] fArr = f1376g;
        float f13 = (fArr[6] * f12) + (fArr[3] * f10) + (fArr[0] * f6);
        float f14 = (fArr[7] * f12) + (fArr[4] * f10) + (fArr[1] * f6);
        float f15 = (fArr[8] * f12) + (fArr[5] * f10) + (fArr[2] * f6);
        float f16 = f14 * f14 * f14;
        float f17 = f15 * f15 * f15;
        float[] fArr2 = f1375f;
        float f18 = (fArr2[6] * f17) + (fArr2[3] * f16) + (fArr2[0] * f13 * f13 * f13);
        return (Float.floatToRawIntBits((fArr2[7] * f17) + (fArr2[4] * f16) + (fArr2[1] * r11)) & 4294967295L) | (Float.floatToRawIntBits(f18) << 32);
    }

    @Override // B0.c
    public final float e(float f6, float f10, float f11) {
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            f6 = 0.0f;
        }
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        if (f10 < -0.5f) {
            f10 = -0.5f;
        }
        if (f10 > 0.5f) {
            f10 = 0.5f;
        }
        if (f11 < -0.5f) {
            f11 = -0.5f;
        }
        float f12 = f11 <= 0.5f ? f11 : 0.5f;
        float[] fArr = f1376g;
        float f13 = (fArr[6] * f12) + (fArr[3] * f10) + (fArr[0] * f6);
        float f14 = (fArr[7] * f12) + (fArr[4] * f10) + (fArr[1] * f6);
        float f15 = (fArr[8] * f12) + (fArr[5] * f10) + (fArr[2] * f6);
        float f16 = f13 * f13 * f13;
        float f17 = f14 * f14 * f14;
        float f18 = f15 * f15 * f15;
        float[] fArr2 = f1375f;
        return (fArr2[8] * f18) + (fArr2[5] * f17) + (fArr2[2] * f16);
    }

    @Override // B0.c
    public final long f(float f6, float f10, float f11, float f12, c cVar) {
        float[] fArr = f1373d;
        float f13 = (fArr[6] * f11) + (fArr[3] * f10) + (fArr[0] * f6);
        float f14 = (fArr[7] * f11) + (fArr[4] * f10) + (fArr[1] * f6);
        float f15 = (fArr[8] * f11) + (fArr[5] * f10) + (fArr[2] * f6);
        float c2 = q1.s.c(f13);
        float c4 = q1.s.c(f14);
        float c10 = q1.s.c(f15);
        float[] fArr2 = f1374e;
        return M.b((fArr2[6] * c10) + (fArr2[3] * c4) + (fArr2[0] * c2), (fArr2[7] * c10) + (fArr2[4] * c4) + (fArr2[1] * c2), (fArr2[8] * c10) + (fArr2[5] * c4) + (fArr2[2] * c2), f12, cVar);
    }
}
