package z2;

import java.util.Arrays;
import mi.AbstractC4307q;

/* renamed from: z2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5382h {

    /* renamed from: h, reason: collision with root package name */
    public static final C5382h f58888h = new C5382h(1, 2, 3, -1, -1, null);

    /* renamed from: a, reason: collision with root package name */
    public final int f58889a;

    /* renamed from: b, reason: collision with root package name */
    public final int f58890b;

    /* renamed from: c, reason: collision with root package name */
    public final int f58891c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f58892d;

    /* renamed from: e, reason: collision with root package name */
    public final int f58893e;

    /* renamed from: f, reason: collision with root package name */
    public final int f58894f;

    /* renamed from: g, reason: collision with root package name */
    public int f58895g;

    static {
        j0.f.q(0, 1, 2, 3, 4);
        C2.P.L(5);
    }

    public C5382h(int i10, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f58889a = i10;
        this.f58890b = i11;
        this.f58891c = i12;
        this.f58892d = bArr;
        this.f58893e = i13;
        this.f58894f = i14;
    }

    public static String a(int i10) {
        return i10 != -1 ? i10 != 1 ? i10 != 2 ? j0.f.f(i10, "Undefined color range ") : "Limited range" : "Full range" : "Unset color range";
    }

    public static String b(int i10) {
        return i10 != -1 ? i10 != 6 ? i10 != 1 ? i10 != 2 ? j0.f.f(i10, "Undefined color space ") : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    public static String c(int i10) {
        return i10 != -1 ? i10 != 10 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 6 ? i10 != 7 ? j0.f.f(i10, "Undefined color transfer ") : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public static boolean e(C5382h c5382h) {
        if (c5382h == null) {
            return true;
        }
        int i10 = c5382h.f58889a;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = c5382h.f58890b;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = c5382h.f58891c;
        if ((i12 != -1 && i12 != 3) || c5382h.f58892d != null) {
            return false;
        }
        int i13 = c5382h.f58894f;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = c5382h.f58893e;
        return i14 == -1 || i14 == 8;
    }

    public static int f(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int g(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    public final boolean d() {
        return (this.f58889a == -1 || this.f58890b == -1 || this.f58891c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5382h.class == obj.getClass()) {
            C5382h c5382h = (C5382h) obj;
            if (this.f58889a == c5382h.f58889a && this.f58890b == c5382h.f58890b && this.f58891c == c5382h.f58891c && Arrays.equals(this.f58892d, c5382h.f58892d) && this.f58893e == c5382h.f58893e && this.f58894f == c5382h.f58894f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f58895g == 0) {
            this.f58895g = ((AbstractC4307q.d((((((527 + this.f58889a) * 31) + this.f58890b) * 31) + this.f58891c) * 31, 31, this.f58892d) + this.f58893e) * 31) + this.f58894f;
        }
        return this.f58895g;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ColorInfo(");
        sb2.append(b(this.f58889a));
        sb2.append(", ");
        sb2.append(a(this.f58890b));
        sb2.append(", ");
        sb2.append(c(this.f58891c));
        sb2.append(", ");
        sb2.append(this.f58892d != null);
        sb2.append(", ");
        String str2 = "NA";
        int i10 = this.f58893e;
        if (i10 != -1) {
            str = i10 + "bit Luma";
        } else {
            str = "NA";
        }
        sb2.append(str);
        sb2.append(", ");
        int i11 = this.f58894f;
        if (i11 != -1) {
            str2 = i11 + "bit Chroma";
        }
        return A.B.q(sb2, str2, ")");
    }
}
