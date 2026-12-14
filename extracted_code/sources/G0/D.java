package G0;

import A0.C0067k;
import android.graphics.Path;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes3.dex */
public abstract class D {
    public static final void a(C0067k c0067k, double d7, double d8, double d10, double d11, double d12, double d13, double d14, boolean z5, boolean z6) {
        double d15;
        double d16;
        double d17 = d12;
        double d18 = (d14 / 180) * 3.141592653589793d;
        double cos = Math.cos(d18);
        double sin = Math.sin(d18);
        double d19 = ((d8 * sin) + (d7 * cos)) / d17;
        double d20 = ((d8 * cos) + ((-d7) * sin)) / d13;
        double d21 = ((d11 * sin) + (d10 * cos)) / d17;
        double d22 = ((d11 * cos) + ((-d10) * sin)) / d13;
        double d23 = d19 - d21;
        double d24 = d20 - d22;
        double d25 = 2;
        double d26 = (d19 + d21) / d25;
        double d27 = (d20 + d22) / d25;
        double d28 = (d24 * d24) + (d23 * d23);
        if (d28 == 0.0d) {
            return;
        }
        double d29 = (1.0d / d28) - 0.25d;
        if (d29 < 0.0d) {
            double sqrt = (float) (Math.sqrt(d28) / 1.99999d);
            a(c0067k, d7, d8, d10, d11, d17 * sqrt, d13 * sqrt, d14, z5, z6);
            return;
        }
        double sqrt2 = Math.sqrt(d29);
        double d30 = d23 * sqrt2;
        double d31 = sqrt2 * d24;
        if (z5 == z6) {
            d15 = d26 - d31;
            d16 = d27 + d30;
        } else {
            d15 = d26 + d31;
            d16 = d27 - d30;
        }
        double atan2 = Math.atan2(d20 - d16, d19 - d15);
        double atan22 = Math.atan2(d22 - d16, d21 - d15) - atan2;
        if (z6 != (atan22 >= 0.0d)) {
            atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d32 = d15 * d17;
        double d33 = d16 * d13;
        double d34 = (d32 * cos) - (d33 * sin);
        double d35 = (d33 * cos) + (d32 * sin);
        double d36 = 4;
        int ceil = (int) Math.ceil(Math.abs((atan22 * d36) / 3.141592653589793d));
        double cos2 = Math.cos(d18);
        double sin2 = Math.sin(d18);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d37 = atan22;
        double d38 = -d17;
        double d39 = d38 * cos2;
        double d40 = d13 * sin2;
        double d41 = (d39 * sin3) - (d40 * cos3);
        double d42 = d38 * sin2;
        double d43 = d13 * cos2;
        double d44 = (cos3 * d43) + (sin3 * d42);
        double d45 = d37 / ceil;
        double d46 = atan2;
        double d47 = d41;
        int i10 = 0;
        double d48 = d7;
        double d49 = d44;
        double d50 = d8;
        while (i10 < ceil) {
            double d51 = d46 + d45;
            double sin4 = Math.sin(d51);
            double cos4 = Math.cos(d51);
            int i11 = i10;
            double d52 = (((d17 * cos2) * cos4) + d34) - (d40 * sin4);
            int i12 = ceil;
            double d53 = (d43 * sin4) + (d17 * sin2 * cos4) + d35;
            double d54 = (d39 * sin4) - (d40 * cos4);
            double d55 = (cos4 * d43) + (sin4 * d42);
            double d56 = d51 - d46;
            double tan = Math.tan(d56 / d25);
            double sqrt3 = ((Math.sqrt(((3.0d * tan) * tan) + d36) - 1) * Math.sin(d56)) / 3;
            c0067k.f309a.cubicTo((float) ((d47 * sqrt3) + d48), (float) ((d49 * sqrt3) + d50), (float) (d52 - (sqrt3 * d54)), (float) (d53 - (sqrt3 * d55)), (float) d52, (float) d53);
            sin2 = sin2;
            d48 = d52;
            i10 = i11 + 1;
            d34 = d34;
            d36 = d36;
            d46 = d51;
            d49 = d55;
            d47 = d54;
            d50 = d53;
            ceil = i12;
            d17 = d12;
        }
    }

    public static final void b(List list, C0067k c0067k) {
        Path path;
        int i10;
        float f6;
        int i11;
        C c2;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        List list2 = list;
        C0067k c0067k2 = c0067k;
        Path path2 = c0067k2.f309a;
        Path path3 = c0067k2.f309a;
        Path.FillType fillType = path2.getFillType();
        Path.FillType fillType2 = Path.FillType.EVEN_ODD;
        boolean z5 = fillType == fillType2;
        path3.rewind();
        if (!z5) {
            fillType2 = Path.FillType.WINDING;
        }
        path3.setFillType(fillType2);
        C c4 = list2.isEmpty() ? C0402k.f5413c : (C) list2.get(0);
        int size = list2.size();
        float f18 = BitmapDescriptorFactory.HUE_RED;
        int i12 = 0;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        float f22 = 0.0f;
        float f23 = 0.0f;
        float f24 = 0.0f;
        while (i12 < size) {
            C c10 = (C) list2.get(i12);
            if (c10 instanceof C0402k) {
                path3.close();
                path = path3;
                i10 = size;
                f6 = f18;
                i11 = i12;
                c2 = c10;
                f19 = f23;
                f21 = f19;
                f20 = f24;
                f22 = f20;
            } else {
                if (c10 instanceof w) {
                    w wVar = (w) c10;
                    float f25 = wVar.f5451c;
                    f21 += f25;
                    float f26 = wVar.f5452d;
                    f22 += f26;
                    path3.rMoveTo(f25, f26);
                    path = path3;
                    i10 = size;
                    f6 = f18;
                    i11 = i12;
                    f23 = f21;
                    f24 = f22;
                } else {
                    if (c10 instanceof o) {
                        o oVar = (o) c10;
                        float f27 = oVar.f5423c;
                        float f28 = oVar.f5424d;
                        path3.moveTo(f27, f28);
                        f22 = f28;
                        f24 = f22;
                        path = path3;
                        f21 = f27;
                        f23 = f21;
                    } else {
                        if (c10 instanceof v) {
                            v vVar = (v) c10;
                            float f29 = vVar.f5450d;
                            float f30 = vVar.f5449c;
                            path3.rLineTo(f30, f29);
                            f21 += f30;
                            f22 += f29;
                        } else if (c10 instanceof n) {
                            n nVar = (n) c10;
                            float f31 = nVar.f5422d;
                            float f32 = nVar.f5421c;
                            c0067k2.c(f32, f31);
                            f21 = f32;
                            path = path3;
                            f22 = f31;
                        } else if (c10 instanceof u) {
                            float f33 = ((u) c10).f5448c;
                            path3.rLineTo(f33, f18);
                            f21 += f33;
                        } else if (c10 instanceof m) {
                            float f34 = ((m) c10).f5420c;
                            c0067k2.c(f34, f22);
                            f21 = f34;
                        } else {
                            if (c10 instanceof A) {
                                f17 = ((A) c10).f5285c;
                                path3.rLineTo(f18, f17);
                            } else if (c10 instanceof B) {
                                float f35 = ((B) c10).f5286c;
                                c0067k2.c(f21, f35);
                                f22 = f35;
                            } else if (c10 instanceof t) {
                                t tVar = (t) c10;
                                path3.rCubicTo(tVar.f5442c, tVar.f5443d, tVar.f5444e, tVar.f5445f, tVar.f5446g, tVar.f5447h);
                                f19 = tVar.f5444e + f21;
                                f20 = tVar.f5445f + f22;
                                f21 += tVar.f5446g;
                                f17 = tVar.f5447h;
                            } else {
                                if (c10 instanceof C0403l) {
                                    C0403l c0403l = (C0403l) c10;
                                    path3.cubicTo(c0403l.f5414c, c0403l.f5415d, c0403l.f5416e, c0403l.f5417f, c0403l.f5418g, c0403l.f5419h);
                                    f19 = c0403l.f5416e;
                                    f20 = c0403l.f5417f;
                                    f13 = c0403l.f5418g;
                                    f14 = c0403l.f5419h;
                                } else if (c10 instanceof y) {
                                    if (c4.f5287a) {
                                        f16 = f22 - f20;
                                        f15 = f21 - f19;
                                    } else {
                                        f15 = f18;
                                        f16 = f15;
                                    }
                                    y yVar = (y) c10;
                                    path3.rCubicTo(f15, f16, yVar.f5457c, yVar.f5458d, yVar.f5459e, yVar.f5460f);
                                    f19 = yVar.f5457c + f21;
                                    f20 = yVar.f5458d + f22;
                                    f21 += yVar.f5459e;
                                    f17 = yVar.f5460f;
                                } else if (c10 instanceof q) {
                                    if (c4.f5287a) {
                                        float f36 = 2;
                                        f21 = (f21 * f36) - f19;
                                        f22 = (f36 * f22) - f20;
                                    }
                                    q qVar = (q) c10;
                                    path3.cubicTo(f21, f22, qVar.f5429c, qVar.f5430d, qVar.f5431e, qVar.f5432f);
                                    f19 = qVar.f5429c;
                                    f20 = qVar.f5430d;
                                    f13 = qVar.f5431e;
                                    f14 = qVar.f5432f;
                                } else if (c10 instanceof x) {
                                    x xVar = (x) c10;
                                    float f37 = xVar.f5456f;
                                    float f38 = xVar.f5455e;
                                    float f39 = xVar.f5454d;
                                    float f40 = xVar.f5453c;
                                    path3.rQuadTo(f40, f39, f38, f37);
                                    float f41 = f40 + f21;
                                    float f42 = f39 + f22;
                                    f21 += f38;
                                    f22 += f37;
                                    f19 = f41;
                                    path = path3;
                                    f20 = f42;
                                } else {
                                    if (c10 instanceof p) {
                                        p pVar = (p) c10;
                                        float f43 = pVar.f5428f;
                                        float f44 = pVar.f5427e;
                                        float f45 = pVar.f5426d;
                                        f12 = pVar.f5425c;
                                        path3.quadTo(f12, f45, f44, f43);
                                        path = path3;
                                        f22 = f43;
                                        f21 = f44;
                                        f20 = f45;
                                    } else if (c10 instanceof z) {
                                        if (c4.f5288b) {
                                            f10 = f21 - f19;
                                            f11 = f22 - f20;
                                        } else {
                                            f10 = f18;
                                            f11 = f10;
                                        }
                                        z zVar = (z) c10;
                                        float f46 = zVar.f5462d;
                                        float f47 = zVar.f5461c;
                                        path3.rQuadTo(f10, f11, f47, f46);
                                        f12 = f10 + f21;
                                        float f48 = f11 + f22;
                                        f21 += f47;
                                        f22 += f46;
                                        path = path3;
                                        f20 = f48;
                                    } else if (c10 instanceof r) {
                                        if (c4.f5288b) {
                                            float f49 = 2;
                                            f21 = (f21 * f49) - f19;
                                            f22 = (f49 * f22) - f20;
                                        }
                                        r rVar = (r) c10;
                                        float f50 = rVar.f5434d;
                                        float f51 = rVar.f5433c;
                                        path3.quadTo(f21, f22, f51, f50);
                                        path = path3;
                                        i10 = size;
                                        f6 = f18;
                                        i11 = i12;
                                        f20 = f22;
                                        c2 = c10;
                                        f22 = f50;
                                        f19 = f21;
                                        f21 = f51;
                                    } else if (c10 instanceof s) {
                                        s sVar = (s) c10;
                                        float f52 = sVar.f5440h + f21;
                                        float f53 = sVar.f5441i + f22;
                                        double d7 = sVar.f5435c;
                                        double d8 = sVar.f5436d;
                                        double d10 = sVar.f5437e;
                                        boolean z6 = sVar.f5438f;
                                        boolean z10 = sVar.f5439g;
                                        i10 = size;
                                        f6 = BitmapDescriptorFactory.HUE_RED;
                                        path = path3;
                                        i11 = i12;
                                        a(c0067k, f21, f22, f52, f53, d7, d8, d10, z6, z10);
                                        f19 = f52;
                                        f21 = f19;
                                        f20 = f53;
                                        f22 = f20;
                                        c2 = c10;
                                    } else {
                                        path = path3;
                                        i10 = size;
                                        f6 = f18;
                                        i11 = i12;
                                        if (!(c10 instanceof C0401j)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        C0401j c0401j = (C0401j) c10;
                                        float f54 = c0401j.f5412i;
                                        float f55 = c0401j.f5411h;
                                        c2 = c10;
                                        a(c0067k, f21, f22, f55, f54, c0401j.f5406c, c0401j.f5407d, c0401j.f5408e, c0401j.f5409f, c0401j.f5410g);
                                        f20 = f54;
                                        f22 = f20;
                                        f19 = f55;
                                        f21 = f19;
                                    }
                                    i10 = size;
                                    f6 = f18;
                                    i11 = i12;
                                    c2 = c10;
                                    f19 = f12;
                                }
                                f22 = f14;
                                path = path3;
                                f21 = f13;
                            }
                            f22 += f17;
                        }
                        path = path3;
                    }
                    i10 = size;
                    f6 = f18;
                    i11 = i12;
                }
                c2 = c10;
            }
            i12 = i11 + 1;
            list2 = list;
            c0067k2 = c0067k;
            size = i10;
            path3 = path;
            c4 = c2;
            f18 = f6;
        }
    }
}
