package B0;

import A0.M;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class k extends c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i10, int i11, long j10, String str) {
        super(i10, j10, str);
        this.f1372d = i11;
    }

    @Override // B0.c
    public final float a(int i10) {
        switch (this.f1372d) {
            case 0:
                return i10 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // B0.c
    public final float b(int i10) {
        switch (this.f1372d) {
            case 0:
                if (i10 == 0) {
                    return BitmapDescriptorFactory.HUE_RED;
                }
                return -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // B0.c
    public final long d(float f6, float f10, float f11) {
        switch (this.f1372d) {
            case 0:
                if (f6 < BitmapDescriptorFactory.HUE_RED) {
                    f6 = 0.0f;
                }
                if (f6 > 100.0f) {
                    f6 = 100.0f;
                }
                if (f10 < -128.0f) {
                    f10 = -128.0f;
                }
                if (f10 > 128.0f) {
                    f10 = 128.0f;
                }
                float f12 = (f6 + 16.0f) / 116.0f;
                float f13 = (f10 * 0.002f) + f12;
                float f14 = f13 > 0.20689656f ? f13 * f13 * f13 : (f13 - 0.13793103f) * 0.12841855f;
                float f15 = f12 > 0.20689656f ? f12 * f12 * f12 : (f12 - 0.13793103f) * 0.12841855f;
                float f16 = f14 * j.f1371e[0];
                return (Float.floatToRawIntBits(f15 * r7[1]) & 4294967295L) | (Float.floatToRawIntBits(f16) << 32);
            default:
                if (f6 < -2.0f) {
                    f6 = -2.0f;
                }
                if (f6 > 2.0f) {
                    f6 = 2.0f;
                }
                if (f10 < -2.0f) {
                    f10 = -2.0f;
                }
                return (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f10 <= 2.0f ? f10 : 2.0f) & 4294967295L);
        }
    }

    @Override // B0.c
    public final float e(float f6, float f10, float f11) {
        switch (this.f1372d) {
            case 0:
                if (f6 < BitmapDescriptorFactory.HUE_RED) {
                    f6 = 0.0f;
                }
                if (f6 > 100.0f) {
                    f6 = 100.0f;
                }
                if (f11 < -128.0f) {
                    f11 = -128.0f;
                }
                if (f11 > 128.0f) {
                    f11 = 128.0f;
                }
                float f12 = ((f6 + 16.0f) / 116.0f) - (f11 * 0.005f);
                return (f12 > 0.20689656f ? f12 * f12 * f12 : 0.12841855f * (f12 - 0.13793103f)) * j.f1371e[2];
            default:
                if (f11 < -2.0f) {
                    f11 = -2.0f;
                }
                if (f11 > 2.0f) {
                    return 2.0f;
                }
                return f11;
        }
    }

    @Override // B0.c
    public final long f(float f6, float f10, float f11, float f12, c cVar) {
        switch (this.f1372d) {
            case 0:
                float[] fArr = j.f1371e;
                float f13 = f6 / fArr[0];
                float f14 = f10 / fArr[1];
                float f15 = f11 / fArr[2];
                float cbrt = f13 > 0.008856452f ? (float) Math.cbrt(f13) : (f13 * 7.787037f) + 0.13793103f;
                float cbrt2 = f14 > 0.008856452f ? (float) Math.cbrt(f14) : (f14 * 7.787037f) + 0.13793103f;
                float f16 = (116.0f * cbrt2) - 16.0f;
                float f17 = (cbrt - cbrt2) * 500.0f;
                float cbrt3 = (cbrt2 - (f15 > 0.008856452f ? (float) Math.cbrt(f15) : (f15 * 7.787037f) + 0.13793103f)) * 200.0f;
                if (f16 < BitmapDescriptorFactory.HUE_RED) {
                    f16 = 0.0f;
                }
                if (f16 > 100.0f) {
                    f16 = 100.0f;
                }
                if (f17 < -128.0f) {
                    f17 = -128.0f;
                }
                if (f17 > 128.0f) {
                    f17 = 128.0f;
                }
                if (cbrt3 < -128.0f) {
                    cbrt3 = -128.0f;
                }
                return M.b(f16, f17, cbrt3 <= 128.0f ? cbrt3 : 128.0f, f12, cVar);
            default:
                if (f6 < -2.0f) {
                    f6 = -2.0f;
                }
                if (f6 > 2.0f) {
                    f6 = 2.0f;
                }
                if (f10 < -2.0f) {
                    f10 = -2.0f;
                }
                if (f10 > 2.0f) {
                    f10 = 2.0f;
                }
                if (f11 < -2.0f) {
                    f11 = -2.0f;
                }
                return M.b(f6, f10, f11 <= 2.0f ? f11 : 2.0f, f12, cVar);
        }
    }
}
