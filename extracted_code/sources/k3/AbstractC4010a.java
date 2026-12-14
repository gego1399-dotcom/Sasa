package k3;

import C2.AbstractC0209b;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;

/* renamed from: k3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4010a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f50404a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, JosStatusCodes.RTN_CODE_COMMON_ERROR, 7350};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f50405b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static byte[] a(int i10, int i11) {
        int i12 = -1;
        for (int i13 = 0; i13 < 13; i13++) {
            if (i10 == f50404a[i13]) {
                i12 = i13;
            }
        }
        int i14 = -1;
        for (int i15 = 0; i15 < 16; i15++) {
            if (i11 == f50405b[i15]) {
                i14 = i15;
            }
        }
        if (i10 == -1 || i14 == -1) {
            throw new IllegalArgumentException(j0.f.g(i10, "Invalid sample rate or number of channels: ", i11, ", "));
        }
        return b(2, i12, i14);
    }

    public static byte[] b(int i10, int i11, int i12) {
        return new byte[]{(byte) (((i10 << 3) & 248) | ((i11 >> 1) & 7)), (byte) (((i11 << 7) & 128) | ((i12 << 3) & 120))};
    }

    public static void c(String str, boolean z5) {
        if (!z5) {
            throw z2.F.a(null, str);
        }
    }

    public static int d(int i10) {
        if (i10 == 20) {
            return 63750;
        }
        if (i10 == 30) {
            return 2250000;
        }
        switch (i10) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i10) {
                    case 14:
                        return 3062500;
                    case 15:
                        return JosStatusCodes.RTN_CODE_COMMON_ERROR;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static int e(C2.x xVar) {
        int i10 = xVar.i(4);
        if (i10 == 15) {
            if (xVar.b() >= 24) {
                return xVar.i(24);
            }
            throw z2.F.a(null, "AAC header insufficient data");
        }
        if (i10 < 13) {
            return f50404a[i10];
        }
        throw z2.F.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static E3.g f(C2.x xVar, boolean z5) {
        int i10 = xVar.i(5);
        if (i10 == 31) {
            i10 = xVar.i(6) + 32;
        }
        int e10 = e(xVar);
        int i11 = xVar.i(4);
        String f6 = j0.f.f(i10, "mp4a.40.");
        if (i10 == 5 || i10 == 29) {
            e10 = e(xVar);
            int i12 = xVar.i(5);
            if (i12 == 31) {
                i12 = xVar.i(6) + 32;
            }
            i10 = i12;
            if (i10 == 22) {
                i11 = xVar.i(4);
            }
        }
        if (z5) {
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 6 && i10 != 7 && i10 != 17) {
                switch (i10) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw z2.F.c("Unsupported audio object type: " + i10);
                }
            }
            if (xVar.h()) {
                AbstractC0209b.g("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (xVar.h()) {
                xVar.t(14);
            }
            boolean h6 = xVar.h();
            if (i11 == 0) {
                throw new UnsupportedOperationException();
            }
            if (i10 == 6 || i10 == 20) {
                xVar.t(3);
            }
            if (h6) {
                if (i10 == 22) {
                    xVar.t(16);
                }
                if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                    xVar.t(3);
                }
                xVar.t(1);
            }
            switch (i10) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i13 = xVar.i(2);
                    if (i13 == 2 || i13 == 3) {
                        throw z2.F.c("Unsupported epConfig: " + i13);
                    }
            }
        }
        int i14 = f50405b[i11];
        if (i14 != -1) {
            return new E3.g(e10, i14, f6);
        }
        throw z2.F.a(null, null);
    }
}
