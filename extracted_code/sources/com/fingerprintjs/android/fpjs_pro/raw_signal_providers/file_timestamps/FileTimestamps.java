package com.fingerprintjs.android.fpjs_pro.raw_signal_providers.file_timestamps;

import Re.j;
import com.fingerprintjs.android.fpjs_pro_internal.G2;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes3.dex */
public final class FileTimestamps {

    /* renamed from: d, reason: collision with root package name */
    public static int f26932d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f26933e = 1;

    /* renamed from: a, reason: collision with root package name */
    public final long f26934a;

    /* renamed from: b, reason: collision with root package name */
    public final long f26935b;

    /* renamed from: c, reason: collision with root package name */
    public final long f26936c;

    public FileTimestamps(long j10, long j11, long j12) {
        this.f26934a = j10;
        this.f26935b = j11;
        this.f26936c = j12;
    }

    public static /* synthetic */ Number b(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i15;
        int i17 = ~i10;
        int i18 = (~(i16 | i17)) | (~(i15 | i10)) | (~(i12 | i10));
        int i19 = ~i12;
        int i20 = (~(i19 | i10)) | i15;
        int i21 = (~(i10 | i15 | i12)) | (~(i19 | i17));
        int i22 = 1538392064 * i11;
        int i23 = ((-1109524480) * i14) + ((-375259136) * i13) + i22 + (462509112 * i21) + (925018224 * i20) + ((-462509112) * i18) + (1075882953 * i12) + (i15 * 1075882953) + 1902575616;
        int j10 = j.j(i14, -1711780345, ((-373584967) * i13) + i15 + i12 + i11);
        int i24 = i20 * 1264;
        int i25 = i21 * 632;
        int i26 = i11 * 235013625;
        int i27 = i13 * 915899377;
        int i28 = i14 * (-1709701169);
        int k10 = j.k(j10, 1974403072, i28 + i27 + i26 + i25 + i24 + (i18 * (-632)) + (i12 * 235012993) + ((i15 * 235012993) - 778813113), -848756736, (585564160 * j10) + i23);
        if (k10 == 1) {
            FileTimestamps fileTimestamps = (FileTimestamps) objArr[0];
            int i29 = f26933e;
            f26932d = (i29 + 1) % 128;
            long j11 = fileTimestamps.f26935b;
            int i30 = (i29 & 69) + (i29 | 69);
            f26932d = i30 % 128;
            if (i30 % 2 == 0) {
                return Long.valueOf(j11);
            }
            throw null;
        }
        if (k10 != 2) {
            FileTimestamps fileTimestamps2 = (FileTimestamps) objArr[0];
            int i31 = f26932d;
            f26933e = (i31 + 91) % 128;
            long j12 = fileTimestamps2.f26934a;
            int i32 = i31 + 59;
            f26933e = i32 % 128;
            if (i32 % 2 != 0) {
                return Long.valueOf(j12);
            }
            int i33 = 94 / 0;
            return Long.valueOf(j12);
        }
        FileTimestamps fileTimestamps3 = (FileTimestamps) objArr[0];
        int i34 = f26933e;
        f26932d = ((i34 ^ 53) + ((i34 & 53) << 1)) % 128;
        int hashCode = Long.hashCode(fileTimestamps3.f26934a);
        int i35 = hashCode * 31;
        int hashCode2 = Long.hashCode(fileTimestamps3.f26935b);
        int a2 = G2.a();
        int i36 = ((hashCode2 * 141) - (~(-(-(hashCode * (-4309)))))) - 1;
        int i37 = ~hashCode2;
        int i38 = ~((i37 ^ i35) | (i37 & i35));
        int i39 = ~((i37 ^ a2) | (i37 & a2));
        int i40 = -(-(((i38 & i39) | (i38 ^ i39)) * (-280)));
        int i41 = (i36 ^ i40) + ((i36 & i40) << 1);
        int i42 = ~i35;
        int i43 = (((~((i42 ^ a2) | (i42 & a2))) | i39) * 140) + i41;
        int i44 = (i37 ^ i42) | (i37 & i42);
        int i45 = ~((i44 & a2) | (i44 ^ a2));
        int i46 = ~a2;
        int i47 = i37 | i46;
        int i48 = ~((i47 & i35) | (i47 ^ i35));
        int i49 = (i48 & i45) | (i45 ^ i48);
        int i50 = ~((i42 ^ i46) | (i46 & i42) | hashCode2);
        int i51 = -(-(((i49 & i50) | (i49 ^ i50)) * 140));
        int i52 = ((i43 ^ i51) + ((i51 & i43) << 1)) * 31;
        int hashCode3 = Long.hashCode(fileTimestamps3.f26936c);
        int i53 = (i52 & hashCode3) + (hashCode3 | i52);
        int i54 = f26932d;
        int i55 = (i54 & 125) + (i54 | 125);
        f26933e = i55 % 128;
        if (i55 % 2 != 0) {
            return Integer.valueOf(i53);
        }
        throw null;
    }

    public final long a() {
        int i10 = f26932d;
        int i11 = ((i10 | 77) << 1) - (i10 ^ 77);
        f26933e = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        int i12 = i10 + 111;
        f26933e = i12 % 128;
        int i13 = i12 % 2;
        long j10 = this.f26936c;
        if (i13 == 0) {
            int i14 = 41 / 0;
        }
        return j10;
    }

    public final boolean equals(Object obj) {
        int i10 = f26933e;
        int i11 = ((i10 ^ 91) + ((i10 & 91) << 1)) % 128;
        f26932d = i11;
        if (this == obj) {
            int i12 = (i10 + 103) % 128;
            f26932d = i12;
            int i13 = ((i12 | 81) << 1) - (i12 ^ 81);
            f26933e = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = 70 / 0;
            }
            return true;
        }
        if (!(obj instanceof FileTimestamps)) {
            f26933e = ((i11 ^ 19) + ((i11 & 19) << 1)) % 128;
            return false;
        }
        FileTimestamps fileTimestamps = (FileTimestamps) obj;
        if (this.f26934a != fileTimestamps.f26934a) {
            int i15 = (i10 + 65) % 128;
            f26932d = i15;
            f26933e = (i15 + LocationRequest.PRIORITY_NO_POWER) % 128;
            return false;
        }
        if (this.f26935b == fileTimestamps.f26935b) {
            return this.f26936c == fileTimestamps.f26936c;
        }
        f26933e = (i11 + 55) % 128;
        return false;
    }

    public final int hashCode() {
        return ((Integer) b(new Object[]{this}, G2.a(), G2.a(), -641086714, G2.a(), G2.a(), 641086716)).intValue();
    }

    public final String toString() {
        int i10 = f26932d;
        int i11 = ((i10 ^ 63) + ((i10 & 63) << 1)) % 128;
        f26933e = i11;
        f26932d = (i11 + 21) % 128;
        return "";
    }
}
