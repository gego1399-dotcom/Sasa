package A0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.DisplayMetrics;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.function.DoubleUnaryOperator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;
import z0.C5366d;

/* loaded from: classes3.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final L f243a = new L();

    /* renamed from: b, reason: collision with root package name */
    public static Method f244b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f245c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f246d;

    public static final C5365c A(Rect rect) {
        return new C5365c(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final C5365c B(RectF rectF) {
        return new C5365c(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static String C(int i10) {
        return i10 == 0 ? "Clear" : i10 == 1 ? "Src" : i10 == 2 ? "Dst" : i10 == 3 ? "SrcOver" : i10 == 4 ? "DstOver" : i10 == 5 ? "SrcIn" : i10 == 6 ? "DstIn" : i10 == 7 ? "SrcOut" : i10 == 8 ? "DstOut" : i10 == 9 ? "SrcAtop" : i10 == 10 ? "DstAtop" : i10 == 11 ? "Xor" : i10 == 12 ? "Plus" : i10 == 13 ? "Modulate" : i10 == 14 ? "Screen" : i10 == 15 ? "Overlay" : i10 == 16 ? "Darken" : i10 == 17 ? "Lighten" : i10 == 18 ? "ColorDodge" : i10 == 19 ? "ColorBurn" : i10 == 20 ? "HardLight" : i10 == 21 ? "Softlight" : i10 == 22 ? "Difference" : i10 == 23 ? "Exclusion" : i10 == 24 ? "Multiply" : i10 == 25 ? "Hue" : i10 == 26 ? "Saturation" : i10 == 27 ? "Color" : i10 == 28 ? "Luminosity" : "Unknown";
    }

    public static final void D(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    public static final int E(float f6, float[] fArr, int i10) {
        float f10 = BitmapDescriptorFactory.HUE_RED;
        if (f6 >= BitmapDescriptorFactory.HUE_RED) {
            f10 = f6;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        if (Math.abs(f10 - f6) > 1.05E-6f) {
            f10 = Float.NaN;
        }
        fArr[i10] = f10;
        return !Float.isNaN(f10) ? 1 : 0;
    }

    public static final C0059c a(C0064h c0064h) {
        Canvas canvas = AbstractC0060d.f289a;
        C0059c c0059c = new C0059c();
        c0059c.f286a = new Canvas(j(c0064h));
        return c0059c;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long b(float r21, float r22, float r23, float r24, B0.c r25) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.M.b(float, float, float, float, B0.c):long");
    }

    public static final long c(int i10) {
        long j10 = i10 << 32;
        int i11 = C0076u.f327i;
        return j10;
    }

    public static final long d(long j10) {
        long j11 = j10 << 32;
        int i10 = C0076u.f327i;
        return j11;
    }

    public static long e(int i10, int i11, int i12) {
        return c(((i10 & 255) << 16) | (-16777216) | ((i11 & 255) << 8) | (i12 & 255));
    }

    public static C0064h f(int i10, int i11, int i12, int i13) {
        ColorSpace colorSpace;
        ColorSpace rgb;
        int i14 = (i13 & 4) != 0 ? 0 : i12;
        B0.q qVar = B0.d.f1341e;
        z(i14);
        int i15 = Build.VERSION.SDK_INT;
        Bitmap.Config z5 = z(i14);
        if (Intrinsics.areEqual(qVar, qVar)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1351q)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1352r)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1349o)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1346j)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1345i)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1354t)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1353s)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1347k)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1348l)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1343g)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1344h)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1342f)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (Intrinsics.areEqual(qVar, B0.d.m)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (Intrinsics.areEqual(qVar, B0.d.f1350p)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else if (Intrinsics.areEqual(qVar, B0.d.n)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        } else if (i15 < 34 || (colorSpace = y.a(qVar)) == null) {
            if (qVar != null) {
                String str = qVar.f1334a;
                float[] a2 = qVar.f1386d.a();
                B0.r rVar = qVar.f1389g;
                ColorSpace.Rgb.TransferParameters transferParameters = rVar != null ? new ColorSpace.Rgb.TransferParameters(rVar.f1399b, rVar.f1400c, rVar.f1401d, rVar.f1402e, rVar.f1403f, rVar.f1404g, rVar.f1398a) : null;
                if (transferParameters == null) {
                    float[] fArr = qVar.f1390h;
                    final B0.p pVar = qVar.f1394l;
                    final int i16 = 0;
                    DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: A0.w
                        @Override // java.util.function.DoubleUnaryOperator
                        public final double applyAsDouble(double d7) {
                            switch (i16) {
                            }
                            return ((Number) pVar.invoke(Double.valueOf(d7))).doubleValue();
                        }
                    };
                    final B0.p pVar2 = qVar.f1395o;
                    final int i17 = 1;
                    rgb = new ColorSpace.Rgb(str, fArr, a2, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: A0.w
                        @Override // java.util.function.DoubleUnaryOperator
                        public final double applyAsDouble(double d7) {
                            switch (i17) {
                            }
                            return ((Number) pVar2.invoke(Double.valueOf(d7))).doubleValue();
                        }
                    }, qVar.f1387e, qVar.f1388f);
                    return new C0064h(Bitmap.createBitmap((DisplayMetrics) null, i10, i11, z5, true, rgb));
                }
                colorSpace = new ColorSpace.Rgb(str, qVar.f1390h, a2, transferParameters);
            } else {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        rgb = colorSpace;
        return new C0064h(Bitmap.createBitmap((DisplayMetrics) null, i10, i11, z5, true, rgb));
    }

    public static final C0065i g() {
        return new C0065i(new Paint(7));
    }

    public static final long h(float f6, float f10) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
        int i10 = W.f284c;
        return floatToRawIntBits;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long i(float r17, float r18, float r19, float r20, B0.c r21) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.M.i(float, float, float, float, B0.c):long");
    }

    public static final Bitmap j(C0064h c0064h) {
        if (c0064h instanceof C0064h) {
            return c0064h.f300a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final long k(long j10, long j11) {
        float f6;
        float f10;
        long a2 = C0076u.a(j10, C0076u.f(j11));
        float d7 = C0076u.d(j11);
        float d8 = C0076u.d(a2);
        float f11 = 1.0f - d8;
        float f12 = (d7 * f11) + d8;
        float h6 = C0076u.h(a2);
        float h10 = C0076u.h(j11);
        float f13 = BitmapDescriptorFactory.HUE_RED;
        if (f12 == BitmapDescriptorFactory.HUE_RED) {
            f6 = 0.0f;
        } else {
            f6 = (((h10 * d7) * f11) + (h6 * d8)) / f12;
        }
        float g8 = C0076u.g(a2);
        float g9 = C0076u.g(j11);
        if (f12 == BitmapDescriptorFactory.HUE_RED) {
            f10 = 0.0f;
        } else {
            f10 = (((g9 * d7) * f11) + (g8 * d8)) / f12;
        }
        float e10 = C0076u.e(a2);
        float e11 = C0076u.e(j11);
        if (f12 != BitmapDescriptorFactory.HUE_RED) {
            f13 = (((e11 * d7) * f11) + (e10 * d8)) / f12;
        }
        return i(f6, f10, f13, f12, C0076u.f(j11));
    }

    public static void l(C0.d dVar, M m, long j10) {
        if (m instanceof H) {
            C5365c c5365c = ((H) m).f234e;
            float f6 = c5365c.f58660a;
            float f10 = c5365c.f58661b;
            long floatToRawIntBits = (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L);
            float f11 = c5365c.f58662c - c5365c.f58660a;
            float f12 = c5365c.f58663d - c5365c.f58661b;
            dVar.t0(j10, floatToRawIntBits, (Float.floatToRawIntBits(f12) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32), 1.0f, 3);
            return;
        }
        boolean z5 = m instanceof I;
        C0.g gVar = C0.g.f2206a;
        if (!z5) {
            if (!(m instanceof G)) {
                throw new NoWhenBranchMatchedException();
            }
            dVar.n(((G) m).f233e, j10, gVar);
            return;
        }
        I i10 = (I) m;
        C0067k c0067k = i10.f236f;
        if (c0067k != null) {
            dVar.n(c0067k, j10, gVar);
            return;
        }
        C5366d c5366d = i10.f235e;
        float intBitsToFloat = Float.intBitsToFloat((int) (c5366d.f58671h >> 32));
        float f13 = c5366d.f58664a;
        float f14 = c5366d.f58665b;
        long floatToRawIntBits2 = (Float.floatToRawIntBits(f13) << 32) | (Float.floatToRawIntBits(f14) & 4294967295L);
        float b7 = c5366d.b();
        float a2 = c5366d.a();
        dVar.H(j10, floatToRawIntBits2, (Float.floatToRawIntBits(b7) << 32) | (Float.floatToRawIntBits(a2) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat)), gVar);
    }

    public static void m(Canvas canvas, boolean z5) {
        Method method;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            AbstractC0058b.a(canvas, z5);
            return;
        }
        if (!f246d) {
            try {
                if (i10 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f244b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f245c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f244b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f245c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f244b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f245c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f246d = true;
        }
        if (z5) {
            try {
                Method method4 = f244b;
                if (method4 != null) {
                    Intrinsics.checkNotNull(method4);
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z5 || (method = f245c) == null) {
            return;
        }
        Intrinsics.checkNotNull(method);
        method.invoke(canvas, null);
    }

    public static final boolean o(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == BitmapDescriptorFactory.HUE_RED && fArr[2] == BitmapDescriptorFactory.HUE_RED && fArr[3] == BitmapDescriptorFactory.HUE_RED && fArr[4] == BitmapDescriptorFactory.HUE_RED && fArr[5] == 1.0f && fArr[6] == BitmapDescriptorFactory.HUE_RED && fArr[7] == BitmapDescriptorFactory.HUE_RED && fArr[8] == BitmapDescriptorFactory.HUE_RED && fArr[9] == BitmapDescriptorFactory.HUE_RED && fArr[10] == 1.0f && fArr[11] == BitmapDescriptorFactory.HUE_RED && fArr[12] == BitmapDescriptorFactory.HUE_RED && fArr[13] == BitmapDescriptorFactory.HUE_RED && fArr[14] == BitmapDescriptorFactory.HUE_RED && fArr[15] == 1.0f;
    }

    public static final long p(long j10, long j11, float f6) {
        B0.l lVar = B0.d.f1357x;
        long a2 = C0076u.a(j10, lVar);
        long a10 = C0076u.a(j11, lVar);
        float d7 = C0076u.d(a2);
        float h6 = C0076u.h(a2);
        float g8 = C0076u.g(a2);
        float e10 = C0076u.e(a2);
        float d8 = C0076u.d(a10);
        float h10 = C0076u.h(a10);
        float g9 = C0076u.g(a10);
        float e11 = C0076u.e(a10);
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            f6 = 0.0f;
        }
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        return C0076u.a(i(q1.s.g(h6, h10, f6), q1.s.g(g8, g9, f6), q1.s.g(e10, e11, f6), q1.s.g(d7, d8, f6), lVar), C0076u.f(j11));
    }

    public static final float q(long j10) {
        B0.c f6 = C0076u.f(j10);
        if (!B0.b.a(f6.f1335b, B0.b.f1329a)) {
            D.a("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) B0.b.b(f6.f1335b)));
        }
        B0.m mVar = ((B0.q) f6).f1396p;
        double b7 = mVar.b(C0076u.h(j10));
        float b8 = (float) ((mVar.b(C0076u.e(j10)) * 0.0722d) + (mVar.b(C0076u.g(j10)) * 0.7152d) + (b7 * 0.2126d));
        if (b8 < BitmapDescriptorFactory.HUE_RED) {
            b8 = 0.0f;
        }
        if (b8 > 1.0f) {
            return 1.0f;
        }
        return b8;
    }

    public static final int[] r(ArrayList arrayList) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = y(((C0076u) arrayList.get(i10)).f328a);
        }
        return iArr;
    }

    public static final void s(Matrix matrix, float[] fArr) {
        float f6 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        float f12 = fArr[3];
        float f13 = fArr[4];
        float f14 = fArr[5];
        float f15 = fArr[6];
        float f16 = fArr[7];
        float f17 = fArr[8];
        float f18 = fArr[12];
        float f19 = fArr[13];
        float f20 = fArr[15];
        fArr[0] = f6;
        fArr[1] = f13;
        fArr[2] = f18;
        fArr[3] = f10;
        fArr[4] = f14;
        fArr[5] = f19;
        fArr[6] = f12;
        fArr[7] = f16;
        fArr[8] = f20;
        matrix.setValues(fArr);
        fArr[0] = f6;
        fArr[1] = f10;
        fArr[2] = f11;
        fArr[3] = f12;
        fArr[4] = f13;
        fArr[5] = f14;
        fArr[6] = f15;
        fArr[7] = f16;
        fArr[8] = f17;
    }

    public static final void t(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f6 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        float f12 = fArr[3];
        float f13 = fArr[4];
        float f14 = fArr[5];
        float f15 = fArr[6];
        float f16 = fArr[7];
        float f17 = fArr[8];
        fArr[0] = f6;
        fArr[1] = f12;
        fArr[2] = 0.0f;
        fArr[3] = f15;
        fArr[4] = f10;
        fArr[5] = f13;
        fArr[6] = 0.0f;
        fArr[7] = f16;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f11;
        fArr[13] = f14;
        fArr[14] = 0.0f;
        fArr[15] = f17;
    }

    public static final Rect u(q1.p pVar) {
        return new Rect(pVar.f54254a, pVar.f54255b, pVar.f54256c, pVar.f54257d);
    }

    public static final Rect v(C5365c c5365c) {
        return new Rect((int) c5365c.f58660a, (int) c5365c.f58661b, (int) c5365c.f58662c, (int) c5365c.f58663d);
    }

    public static final RectF w(C5365c c5365c) {
        return new RectF(c5365c.f58660a, c5365c.f58661b, c5365c.f58662c, c5365c.f58663d);
    }

    public static final Shader.TileMode x(int i10) {
        if (i10 == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i10 == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i10 == 2) {
            return Shader.TileMode.MIRROR;
        }
        if (i10 == 3 && Build.VERSION.SDK_INT >= 31) {
            return V.a();
        }
        return Shader.TileMode.CLAMP;
    }

    public static final int y(long j10) {
        float[] fArr = B0.d.f1337a;
        return (int) (C0076u.a(j10, B0.d.f1341e) >>> 32);
    }

    public static final Bitmap.Config z(int i10) {
        return i10 == 0 ? Bitmap.Config.ARGB_8888 : i10 == 1 ? Bitmap.Config.ALPHA_8 : i10 == 2 ? Bitmap.Config.RGB_565 : i10 == 3 ? Bitmap.Config.RGBA_F16 : i10 == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public abstract C5365c n();
}
