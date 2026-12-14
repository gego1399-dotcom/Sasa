package I1;

import android.graphics.Path;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.maps.model.CameraPosition;
import kotlin.jvm.internal.j;
import org.mp4parser.boxes.microsoft.XtraBox;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public char f6921a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f6922b;

    public c(char c2, float[] fArr) {
        this.f6921a = c2;
        this.f6922b = fArr;
    }

    public static void a(Path path, float f6, float f10, float f11, float f12, float f13, float f14, float f15, boolean z5, boolean z6) {
        double d7;
        double d8;
        double radians = Math.toRadians(f15);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d10 = f6;
        double d11 = f10;
        double d12 = f13;
        double d13 = ((d11 * sin) + (d10 * cos)) / d12;
        double d14 = f14;
        double d15 = ((d11 * cos) + ((-f6) * sin)) / d14;
        double d16 = f12;
        double d17 = ((d16 * sin) + (f11 * cos)) / d12;
        double d18 = ((d16 * cos) + ((-f11) * sin)) / d14;
        double d19 = d13 - d17;
        double d20 = d15 - d18;
        double d21 = (d13 + d17) / 2.0d;
        double d22 = (d15 + d18) / 2.0d;
        double d23 = (d20 * d20) + (d19 * d19);
        if (d23 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d24 = (1.0d / d23) - 0.25d;
        if (d24 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d23);
            float sqrt = (float) (Math.sqrt(d23) / 1.99999d);
            a(path, f6, f10, f11, f12, f13 * sqrt, sqrt * f14, f15, z5, z6);
            return;
        }
        double sqrt2 = Math.sqrt(d24);
        double d25 = sqrt2 * d19;
        double d26 = sqrt2 * d20;
        if (z5 == z6) {
            d7 = d21 - d26;
            d8 = d22 + d25;
        } else {
            d7 = d21 + d26;
            d8 = d22 - d25;
        }
        double atan2 = Math.atan2(d15 - d8, d13 - d7);
        double atan22 = Math.atan2(d18 - d8, d17 - d7) - atan2;
        if (z6 != (atan22 >= 0.0d)) {
            atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d27 = d7 * d12;
        double d28 = d8 * d14;
        double d29 = (d27 * cos) - (d28 * sin);
        double d30 = (d28 * cos) + (d27 * sin);
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(radians);
        double sin2 = Math.sin(radians);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d31 = -d12;
        double d32 = d31 * cos2;
        double d33 = d14 * sin2;
        double d34 = (d32 * sin3) - (d33 * cos3);
        double d35 = d31 * sin2;
        double d36 = d14 * cos2;
        double d37 = atan22 / ceil;
        double d38 = (cos3 * d36) + (sin3 * d35);
        double d39 = d10;
        double d40 = d11;
        int i10 = 0;
        double d41 = atan2;
        while (i10 < ceil) {
            double d42 = d41 + d37;
            double sin4 = Math.sin(d42);
            double cos4 = Math.cos(d42);
            int i11 = ceil;
            double d43 = (((d12 * cos2) * cos4) + d29) - (d33 * sin4);
            double d44 = (d36 * sin4) + (d12 * sin2 * cos4) + d30;
            double d45 = (d32 * sin4) - (d33 * cos4);
            double d46 = (cos4 * d36) + (sin4 * d35);
            double d47 = d42 - d41;
            double tan = Math.tan(d47 / 2.0d);
            double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d47)) / 3.0d;
            path.rLineTo(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            path.cubicTo((float) ((d34 * sqrt3) + d39), (float) ((d38 * sqrt3) + d40), (float) (d43 - (sqrt3 * d45)), (float) (d44 - (sqrt3 * d46)), (float) d43, (float) d44);
            i10++;
            d40 = d44;
            cos2 = cos2;
            d35 = d35;
            d41 = d42;
            d38 = d46;
            d39 = d43;
            ceil = i11;
            d34 = d45;
            d37 = d37;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(c[] cVarArr, Path path) {
        int i10;
        float[] fArr;
        int i11;
        c cVar;
        int i12;
        char c2;
        float f6;
        float f10;
        c cVar2;
        boolean z5;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        c[] cVarArr2 = cVarArr;
        Path path2 = path;
        float[] fArr2 = new float[6];
        int length = cVarArr2.length;
        int i13 = 0;
        int i14 = 0;
        char c4 = 'm';
        while (i14 < length) {
            c cVar3 = cVarArr2[i14];
            char c10 = cVar3.f6921a;
            float[] fArr3 = cVar3.f6922b;
            float f19 = fArr2[i13];
            float f20 = fArr2[1];
            float f21 = fArr2[2];
            float f22 = fArr2[3];
            float f23 = fArr2[4];
            int i15 = i13;
            float f24 = fArr2[5];
            switch (c10) {
                case 'A':
                case 'a':
                    i10 = 7;
                    break;
                case 'C':
                case 'c':
                    i10 = 6;
                    break;
                case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                case 'V':
                case LocationRequest.PRIORITY_LOW_POWER /* 104 */:
                case 'v':
                    i10 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i10 = 4;
                    break;
                case CameraPosition.TILT_90 /* 90 */:
                case 'z':
                    path2.close();
                    path2.moveTo(f23, f24);
                    f19 = f23;
                    f21 = f19;
                    f20 = f24;
                    f22 = f20;
                default:
                    i10 = 2;
                    break;
            }
            float f25 = f23;
            float f26 = f24;
            float f27 = f19;
            float f28 = f20;
            int i16 = i15;
            while (i16 < fArr3.length) {
                if (c10 == 'A') {
                    fArr = fArr3;
                    i11 = i16;
                    cVar = cVar3;
                    float f29 = f27;
                    float f30 = f28;
                    i12 = i14;
                    c2 = c10;
                    int i17 = i11 + 5;
                    int i18 = i11 + 6;
                    a(path, f29, f30, fArr[i17], fArr[i18], fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3] != BitmapDescriptorFactory.HUE_RED ? 1 : i15, fArr[i11 + 4] != BitmapDescriptorFactory.HUE_RED ? 1 : i15);
                    f21 = fArr[i17];
                    f6 = fArr[i18];
                    f22 = f6;
                    f10 = f21;
                } else if (c10 == 'C') {
                    fArr = fArr3;
                    i11 = i16;
                    i12 = i14;
                    cVar = cVar3;
                    c2 = c10;
                    int i19 = i11 + 2;
                    int i20 = i11 + 3;
                    int i21 = i11 + 4;
                    int i22 = i11 + 5;
                    path2.cubicTo(fArr[i11], fArr[i11 + 1], fArr[i19], fArr[i20], fArr[i21], fArr[i22]);
                    float f31 = fArr[i21];
                    float f32 = fArr[i22];
                    f21 = fArr[i19];
                    f22 = fArr[i20];
                    f6 = f32;
                    f10 = f31;
                } else if (c10 == 'H') {
                    fArr = fArr3;
                    i11 = i16;
                    cVar = cVar3;
                    c2 = c10;
                    f6 = f28;
                    i12 = i14;
                    path2.lineTo(fArr[i11], f6);
                    f10 = fArr[i11];
                } else if (c10 == 'Q') {
                    fArr = fArr3;
                    i11 = i16;
                    i12 = i14;
                    cVar = cVar3;
                    c2 = c10;
                    int i23 = i11 + 1;
                    int i24 = i11 + 2;
                    int i25 = i11 + 3;
                    path2.quadTo(fArr[i11], fArr[i23], fArr[i24], fArr[i25]);
                    float f33 = fArr[i11];
                    float f34 = fArr[i23];
                    float f35 = fArr[i24];
                    float f36 = fArr[i25];
                    f21 = f33;
                    f22 = f34;
                    f10 = f35;
                    f6 = f36;
                } else if (c10 == 'V') {
                    fArr = fArr3;
                    i11 = i16;
                    i12 = i14;
                    cVar = cVar3;
                    f10 = f27;
                    c2 = c10;
                    path2.lineTo(f10, fArr[i11]);
                    f6 = fArr[i11];
                } else if (c10 != 'a') {
                    if (c10 == 'c') {
                        fArr = fArr3;
                        i11 = i16;
                        int i26 = i11 + 2;
                        int i27 = i11 + 3;
                        int i28 = i11 + 4;
                        int i29 = i11 + 5;
                        path2.rCubicTo(fArr[i11], fArr[i11 + 1], fArr[i26], fArr[i27], fArr[i28], fArr[i29]);
                        float f37 = fArr[i26] + f27;
                        float f38 = fArr[i27] + f28;
                        f27 += fArr[i28];
                        f28 += fArr[i29];
                        f21 = f37;
                        f22 = f38;
                    } else if (c10 != 'h') {
                        if (c10 != 'q') {
                            if (c10 != 'v') {
                                if (c10 == 'L') {
                                    fArr = fArr3;
                                    i11 = i16;
                                    int i30 = i11 + 1;
                                    path2.lineTo(fArr[i11], fArr[i30]);
                                    f10 = fArr[i11];
                                    f6 = fArr[i30];
                                } else if (c10 == 'M') {
                                    fArr = fArr3;
                                    i11 = i16;
                                    f10 = fArr[i11];
                                    f6 = fArr[i11 + 1];
                                    if (i11 > 0) {
                                        path2.lineTo(f10, f6);
                                    } else {
                                        path2.moveTo(f10, f6);
                                        f25 = f10;
                                        f26 = f6;
                                    }
                                } else if (c10 != 'S') {
                                    if (c10 == 'T') {
                                        fArr = fArr3;
                                        i11 = i16;
                                        if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                            f27 = (f27 * 2.0f) - f21;
                                            f28 = (f28 * 2.0f) - f22;
                                        }
                                        int i31 = i11 + 1;
                                        path2.quadTo(f27, f28, fArr[i11], fArr[i31]);
                                        f10 = fArr[i11];
                                        f6 = fArr[i31];
                                        cVar = cVar3;
                                        f21 = f27;
                                        f22 = f28;
                                    } else if (c10 == 'l') {
                                        fArr = fArr3;
                                        i11 = i16;
                                        int i32 = i11 + 1;
                                        path2.rLineTo(fArr[i11], fArr[i32]);
                                        f27 += fArr[i11];
                                        f14 = fArr[i32];
                                    } else if (c10 == 'm') {
                                        fArr = fArr3;
                                        i11 = i16;
                                        float f39 = fArr[i11];
                                        f27 += f39;
                                        float f40 = fArr[i11 + 1];
                                        f28 += f40;
                                        if (i11 > 0) {
                                            path2.rLineTo(f39, f40);
                                        } else {
                                            path2.rMoveTo(f39, f40);
                                            cVar = cVar3;
                                            f10 = f27;
                                            f25 = f10;
                                            f6 = f28;
                                            f26 = f6;
                                        }
                                    } else if (c10 != 's') {
                                        if (c10 != 't') {
                                            fArr = fArr3;
                                            i11 = i16;
                                            cVar = cVar3;
                                            f10 = f27;
                                        } else {
                                            if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                                f17 = f27 - f21;
                                                f18 = f28 - f22;
                                            } else {
                                                f18 = BitmapDescriptorFactory.HUE_RED;
                                                f17 = BitmapDescriptorFactory.HUE_RED;
                                            }
                                            int i33 = i16 + 1;
                                            path2.rQuadTo(f17, f18, fArr3[i16], fArr3[i33]);
                                            float f41 = f17 + f27;
                                            float f42 = f18 + f28;
                                            float f43 = f27 + fArr3[i16];
                                            f28 += fArr3[i33];
                                            f22 = f42;
                                            fArr = fArr3;
                                            i11 = i16;
                                            cVar = cVar3;
                                            f10 = f43;
                                            f21 = f41;
                                        }
                                        f6 = f28;
                                    } else {
                                        if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                            f15 = f28 - f22;
                                            f16 = f27 - f21;
                                        } else {
                                            f16 = BitmapDescriptorFactory.HUE_RED;
                                            f15 = BitmapDescriptorFactory.HUE_RED;
                                        }
                                        int i34 = i16;
                                        int i35 = i34 + 1;
                                        int i36 = i34 + 2;
                                        int i37 = i34 + 3;
                                        fArr = fArr3;
                                        i11 = i34;
                                        path2.rCubicTo(f16, f15, fArr3[i34], fArr3[i35], fArr3[i36], fArr3[i37]);
                                        f11 = fArr[i11] + f27;
                                        f12 = fArr[i35] + f28;
                                        f27 += fArr[i36];
                                        f13 = fArr[i37];
                                    }
                                    i12 = i14;
                                    c2 = c10;
                                } else {
                                    fArr = fArr3;
                                    i11 = i16;
                                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                        f27 = (f27 * 2.0f) - f21;
                                        f28 = (f28 * 2.0f) - f22;
                                    }
                                    float f44 = f27;
                                    float f45 = f28;
                                    int i38 = i11 + 1;
                                    int i39 = i11 + 2;
                                    int i40 = i11 + 3;
                                    path2.cubicTo(f44, f45, fArr[i11], fArr[i38], fArr[i39], fArr[i40]);
                                    f21 = fArr[i11];
                                    f22 = fArr[i38];
                                    f10 = fArr[i39];
                                    f6 = fArr[i40];
                                }
                                i12 = i14;
                                cVar = cVar3;
                                c2 = c10;
                            } else {
                                fArr = fArr3;
                                i11 = i16;
                                path2.rLineTo(BitmapDescriptorFactory.HUE_RED, fArr[i11]);
                                f14 = fArr[i11];
                            }
                            f28 += f14;
                        } else {
                            fArr = fArr3;
                            i11 = i16;
                            int i41 = i11 + 1;
                            int i42 = i11 + 2;
                            int i43 = i11 + 3;
                            path2.rQuadTo(fArr[i11], fArr[i41], fArr[i42], fArr[i43]);
                            f11 = fArr[i11] + f27;
                            f12 = fArr[i41] + f28;
                            f27 += fArr[i42];
                            f13 = fArr[i43];
                        }
                        f28 += f13;
                        f21 = f11;
                        f22 = f12;
                    } else {
                        fArr = fArr3;
                        i11 = i16;
                        path2.rLineTo(fArr[i11], BitmapDescriptorFactory.HUE_RED);
                        f27 += fArr[i11];
                    }
                    cVar = cVar3;
                    f10 = f27;
                    f6 = f28;
                    i12 = i14;
                    c2 = c10;
                } else {
                    fArr = fArr3;
                    i11 = i16;
                    int i44 = i11 + 5;
                    float f46 = fArr[i44] + f27;
                    int i45 = i11 + 6;
                    float f47 = fArr[i45] + f28;
                    float f48 = fArr[i11];
                    float f49 = fArr[i11 + 1];
                    float f50 = fArr[i11 + 2];
                    if (fArr[i11 + 3] != BitmapDescriptorFactory.HUE_RED) {
                        cVar2 = cVar3;
                        z5 = 1;
                    } else {
                        cVar2 = cVar3;
                        z5 = i15;
                    }
                    cVar = cVar2;
                    float f51 = f27;
                    c2 = c10;
                    float f52 = f28;
                    i12 = i14;
                    a(path, f51, f52, f46, f47, f48, f49, f50, z5, fArr[i11 + 4] != BitmapDescriptorFactory.HUE_RED ? 1 : i15);
                    f10 = f51 + fArr[i44];
                    f6 = f52 + fArr[i45];
                    f21 = f10;
                    f22 = f6;
                }
                i16 = i11 + i10;
                path2 = path;
                cVar3 = cVar;
                c10 = c2;
                i14 = i12;
                f27 = f10;
                f28 = f6;
                c4 = c10;
                fArr3 = fArr;
            }
            fArr2[i15] = f27;
            fArr2[1] = f28;
            fArr2[2] = f21;
            fArr2[3] = f22;
            fArr2[4] = f25;
            fArr2[5] = f26;
            c4 = cVar3.f6921a;
            i14++;
            cVarArr2 = cVarArr;
            path2 = path;
            i13 = i15;
        }
    }

    public c(c cVar) {
        this.f6921a = cVar.f6921a;
        float[] fArr = cVar.f6922b;
        this.f6922b = j.r(fArr.length, fArr);
    }
}
