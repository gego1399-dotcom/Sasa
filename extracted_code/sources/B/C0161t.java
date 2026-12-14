package B;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* renamed from: B.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0161t {

    /* renamed from: a, reason: collision with root package name */
    public final float f1266a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1267b;

    /* renamed from: c, reason: collision with root package name */
    public final float f1268c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1269d;

    /* renamed from: e, reason: collision with root package name */
    public final float f1270e;

    /* renamed from: f, reason: collision with root package name */
    public final float f1271f;

    /* renamed from: g, reason: collision with root package name */
    public final float f1272g;

    /* renamed from: h, reason: collision with root package name */
    public float f1273h;

    /* renamed from: i, reason: collision with root package name */
    public float f1274i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f1275j;

    /* renamed from: k, reason: collision with root package name */
    public final float f1276k;

    /* renamed from: l, reason: collision with root package name */
    public final float f1277l;
    public final float m;
    public final float n;

    /* renamed from: o, reason: collision with root package name */
    public final float f1278o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f1279p;

    /* renamed from: q, reason: collision with root package name */
    public final float f1280q;

    /* renamed from: r, reason: collision with root package name */
    public final float f1281r;

    public C0161t(int i10, float f6, float f10, float f11, float f12, float f13, float f14) {
        boolean z5;
        int i11;
        float f15;
        float f16;
        this.f1266a = f6;
        this.f1267b = f10;
        this.f1268c = f11;
        this.f1269d = f12;
        this.f1270e = f13;
        this.f1271f = f14;
        float f17 = f13 - f11;
        float f18 = f14 - f12;
        float f19 = BitmapDescriptorFactory.HUE_RED;
        int i12 = 1;
        boolean z6 = i10 == 1 || (i10 == 4 ? f18 > BitmapDescriptorFactory.HUE_RED : !(i10 != 5 || f18 >= BitmapDescriptorFactory.HUE_RED));
        float f20 = z6 ? -1.0f : 1.0f;
        this.m = f20;
        float f21 = 1 / (f10 - f6);
        this.f1276k = f21;
        float[] fArr = new float[101];
        this.f1275j = fArr;
        boolean z10 = i10 == 3;
        if (z10 || Math.abs(f17) < 0.001f || Math.abs(f18) < 0.001f) {
            float hypot = (float) Math.hypot(f18, f17);
            this.f1272g = hypot;
            this.f1277l = hypot * f21;
            this.f1280q = f17 * f21;
            this.f1281r = f18 * f21;
            this.n = Float.NaN;
            this.f1278o = Float.NaN;
            z5 = true;
        } else {
            this.n = f17 * f20;
            this.f1278o = f18 * (-f20);
            this.f1280q = z6 ? f13 : f11;
            this.f1281r = z6 ? f12 : f14;
            float f22 = f13 - f11;
            float f23 = f12 - f14;
            float[] fArr2 = AbstractC0130d.f1154i;
            int i13 = 90;
            float f24 = 90;
            float f25 = f23;
            float f26 = 0.0f;
            float f27 = 0.0f;
            int i14 = 1;
            while (true) {
                i11 = i12;
                f15 = f19;
                double radians = (float) Math.toRadians((i14 * 90.0d) / i13);
                float sin = ((float) Math.sin(radians)) * f22;
                float cos = ((float) Math.cos(radians)) * f23;
                float f28 = sin - f27;
                f16 = f24;
                f26 += (float) Math.hypot(f28, cos - f25);
                fArr2[i14] = f26;
                i13 = 90;
                if (i14 == 90) {
                    break;
                }
                i14++;
                f25 = cos;
                f24 = f16;
                f19 = f15;
                f27 = sin;
                i12 = i11;
            }
            this.f1272g = f26;
            int i15 = i11;
            while (true) {
                fArr2[i15] = fArr2[i15] / f26;
                if (i15 == 90) {
                    break;
                } else {
                    i15++;
                }
            }
            int length = fArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                float f29 = i16 / 100.0f;
                int binarySearch = Arrays.binarySearch(fArr2, 0, 91, f29);
                if (binarySearch >= 0) {
                    fArr[i16] = binarySearch / f16;
                } else if (binarySearch == -1) {
                    fArr[i16] = f15;
                } else {
                    int i17 = -binarySearch;
                    int i18 = i17 - 2;
                    float f30 = i18;
                    float f31 = fArr2[i18];
                    fArr[i16] = (((f29 - f31) / (fArr2[i17 - 1] - f31)) + f30) / f16;
                }
            }
            this.f1277l = this.f1272g * this.f1276k;
            z5 = z10;
        }
        this.f1279p = z5;
    }

    public final float a() {
        float f6 = this.n * this.f1274i;
        return f6 * this.m * (this.f1277l / ((float) Math.hypot(f6, (-this.f1278o) * this.f1273h)));
    }

    public final float b() {
        float f6 = this.n * this.f1274i;
        float f10 = (-this.f1278o) * this.f1273h;
        return f10 * this.m * (this.f1277l / ((float) Math.hypot(f6, f10)));
    }

    public final void c(float f6) {
        float f10 = (this.m == -1.0f ? this.f1267b - f6 : f6 - this.f1266a) * this.f1276k;
        float f11 = BitmapDescriptorFactory.HUE_RED;
        if (f10 > BitmapDescriptorFactory.HUE_RED) {
            f11 = 1.0f;
            if (f10 < 1.0f) {
                float f12 = f10 * 100;
                int i10 = (int) f12;
                float[] fArr = this.f1275j;
                float f13 = fArr[i10];
                f11 = AbstractC0032a.a(fArr[i10 + 1], f13, f12 - i10, f13);
            }
        }
        double d7 = f11 * 1.5707964f;
        this.f1273h = (float) Math.sin(d7);
        this.f1274i = (float) Math.cos(d7);
    }
}
