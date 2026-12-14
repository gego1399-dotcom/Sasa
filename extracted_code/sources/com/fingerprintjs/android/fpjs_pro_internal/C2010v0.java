package com.fingerprintjs.android.fpjs_pro_internal;

import android.media.MediaDrm;
import android.os.Build;
import java.security.MessageDigest;
import java.util.UUID;
import kotlin.collections.ArraysKt;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.v0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2010v0 {

    /* renamed from: a, reason: collision with root package name */
    public static int f28480a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f28481b = 1;

    public static String a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i13;
        int i17 = ~i15;
        int i18 = (~(i16 | i17 | i12)) | (~(i13 | i15 | i12));
        int i19 = ~i12;
        int i20 = (~(i17 | i13)) | (~(i17 | i19));
        int i21 = (~(i12 | i15)) | (~(i16 | i19));
        int i22 = (452984832 * i10) + (1390411776 * i14) + (477102080 * i11) + ((-996813045) * i21) + (1993626090 * i20) + (996813045 * i18) + ((-1516524009) * i15) + (1473915126 * i13) + 752877568;
        int j10 = Re.j.j(i10, 483938512, ((-564018846) * i14) + i13 + i15 + i11);
        if (Re.j.k(j10, 1868693504, (i10 * 1098359728) + (i14 * 578355822) + (i11 * 1456093799) + (i21 * 877) + (i20 * (-1754)) + (i18 * (-877)) + (i15 * 1456095553) + ((i13 * 1456092922) - 824780772), 2110914560, ((-1135738880) * j10) + i22) == 1) {
            int i23 = f28481b + 109;
            f28480a = i23 % 128;
            int i24 = i23 % 2;
            Object[] objArr2 = new Object[0];
            int a2 = C2020x2.a();
            int a10 = C2020x2.a();
            int a11 = C2020x2.a();
            int a12 = C2020x2.a();
            if (i24 == 0) {
                return a(objArr2, a12, a10, a2, 59694023, a11, -59694023);
            }
            int i25 = 26 / 0;
            return a(objArr2, a12, a10, a2, 59694023, a11, -59694023);
        }
        MediaDrm mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
        byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
        int i26 = f28481b + 83;
        f28480a = i26 % 128;
        if (i26 % 2 == 0 && Build.VERSION.SDK_INT < 28) {
            mediaDrm.release();
            f28480a = (f28481b + 89) % 128;
        } else {
            int i27 = f28480a;
            f28481b = ((i27 ^ 49) + ((i27 & 49) << 1)) % 128;
            mediaDrm.release();
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(propertyByteArray);
        byte[] digest = messageDigest.digest();
        int i28 = (C1933e.f28040d + 9) % 128;
        C1933e.f28039c = i28;
        int i29 = (i28 & 51) + (i28 | 51);
        C1933e.f28040d = i29 % 128;
        String R5 = i29 % 2 == 0 ? ArraysKt.R(digest, "", 1, L1.f27240c, 118) : ArraysKt.R(digest, "", 0, L1.f27240c, 30);
        int i30 = C1933e.f28039c;
        int i31 = i30 + 17;
        C1933e.f28040d = i31 % 128;
        if (i31 % 2 == 0) {
            int i32 = 47 / 0;
        }
        C1933e.f28040d = (((i30 | 107) << 1) - (i30 ^ 107)) % 128;
        int i33 = f28481b + 19;
        f28480a = i33 % 128;
        if (i33 % 2 == 0) {
            return R5;
        }
        throw null;
    }
}
