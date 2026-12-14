package A0;

import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import x8.AbstractC5192a;

/* renamed from: A0.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0076u {

    /* renamed from: b, reason: collision with root package name */
    public static final long f320b = M.d(DefaultColors.PRIMARY);

    /* renamed from: c, reason: collision with root package name */
    public static final long f321c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f322d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f323e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f324f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f325g;

    /* renamed from: h, reason: collision with root package name */
    public static final long f326h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f327i = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f328a;

    static {
        M.d(4282664004L);
        f321c = M.d(4287137928L);
        M.d(4291611852L);
        f322d = M.d(4294967295L);
        f323e = M.d(4294901760L);
        M.d(4278255360L);
        f324f = M.d(4278190335L);
        M.d(4294967040L);
        M.d(4278255615L);
        M.d(4294902015L);
        f325g = M.c(0);
        f326h = M.b(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, B0.d.u);
    }

    public /* synthetic */ C0076u(long j10) {
        this.f328a = j10;
    }

    public static final long a(long j10, B0.c cVar) {
        B0.g gVar;
        B0.c f6 = f(j10);
        int i10 = f6.f1336c;
        int i11 = cVar.f1336c;
        if ((i10 | i11) < 0) {
            gVar = B0.j.e(f6, cVar);
        } else {
            y.z zVar = B0.h.f1366a;
            int i12 = i10 | (i11 << 6);
            Object b7 = zVar.b(i12);
            if (b7 == null) {
                b7 = B0.j.e(f6, cVar);
                zVar.h(i12, b7);
            }
            gVar = (B0.g) b7;
        }
        return gVar.a(j10);
    }

    public static long b(float f6, long j10) {
        return M.b(h(j10), g(j10), e(j10), f6, f(j10));
    }

    public static final boolean c(long j10, long j11) {
        return j10 == j11;
    }

    public static final float d(long j10) {
        float O6;
        float f6;
        if ((63 & j10) == 0) {
            O6 = (float) AbstractC5192a.O((j10 >>> 56) & 255);
            f6 = 255.0f;
        } else {
            O6 = (float) AbstractC5192a.O((j10 >>> 6) & 1023);
            f6 = 1023.0f;
        }
        return O6 / f6;
    }

    public static final float e(long j10) {
        int i10;
        int i11;
        int i12;
        if ((63 & j10) == 0) {
            return ((float) AbstractC5192a.O((j10 >>> 32) & 255)) / 255.0f;
        }
        short s6 = (short) ((j10 >>> 16) & 65535);
        int i13 = 32768 & s6;
        int i14 = ((65535 & s6) >>> 10) & 31;
        int i15 = s6 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - z.f332a;
                return i13 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final B0.c f(long j10) {
        float[] fArr = B0.d.f1337a;
        return B0.d.f1358y[(int) (j10 & 63)];
    }

    public static final float g(long j10) {
        int i10;
        int i11;
        int i12;
        if ((63 & j10) == 0) {
            return ((float) AbstractC5192a.O((j10 >>> 40) & 255)) / 255.0f;
        }
        short s6 = (short) ((j10 >>> 32) & 65535);
        int i13 = 32768 & s6;
        int i14 = ((65535 & s6) >>> 10) & 31;
        int i15 = s6 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - z.f332a;
                return i13 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final float h(long j10) {
        int i10;
        int i11;
        int i12;
        if ((63 & j10) == 0) {
            return ((float) AbstractC5192a.O((j10 >>> 48) & 255)) / 255.0f;
        }
        short s6 = (short) ((j10 >>> 48) & 65535);
        int i13 = 32768 & s6;
        int i14 = ((65535 & s6) >>> 10) & 31;
        int i15 = s6 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - z.f332a;
                return i13 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static String i(long j10) {
        StringBuilder sb2 = new StringBuilder("Color(");
        sb2.append(h(j10));
        sb2.append(", ");
        sb2.append(g(j10));
        sb2.append(", ");
        sb2.append(e(j10));
        sb2.append(", ");
        sb2.append(d(j10));
        sb2.append(", ");
        return Rh.C.s(sb2, f(j10).f1334a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0076u) {
            return this.f328a == ((C0076u) obj).f328a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f328a);
    }

    public final String toString() {
        return i(this.f328a);
    }
}
