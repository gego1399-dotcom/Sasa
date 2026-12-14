package Vl;

import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* renamed from: Vl.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1010a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f17136a;

    static {
        C1022m c1022m = C1022m.f17163d;
        f17136a = C5200d.f("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").f17164a;
        C5200d.f("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
    }

    public static String a(byte[] bArr) {
        Intrinsics.d(bArr, "<this>");
        byte[] map = f17136a;
        Intrinsics.d(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            byte b7 = bArr[i10];
            int i12 = i10 + 2;
            byte b8 = bArr[i10 + 1];
            i10 += 3;
            byte b10 = bArr[i12];
            bArr2[i11] = map[(b7 & 255) >> 2];
            bArr2[i11 + 1] = map[((b7 & 3) << 4) | ((b8 & 255) >> 4)];
            int i13 = i11 + 3;
            bArr2[i11 + 2] = map[((b8 & 15) << 2) | ((b10 & 255) >> 6)];
            i11 += 4;
            bArr2[i13] = map[b10 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b11 = bArr[i10];
            bArr2[i11] = map[(b11 & 255) >> 2];
            bArr2[i11 + 1] = map[(b11 & 3) << 4];
            bArr2[i11 + 2] = 61;
            bArr2[i11 + 3] = 61;
        } else if (length2 == 2) {
            int i14 = i10 + 1;
            byte b12 = bArr[i10];
            byte b13 = bArr[i14];
            bArr2[i11] = map[(b12 & 255) >> 2];
            bArr2[i11 + 1] = map[((b12 & 3) << 4) | ((b13 & 255) >> 4)];
            bArr2[i11 + 2] = map[(b13 & 15) << 2];
            bArr2[i11 + 3] = 61;
        }
        return new String(bArr2, kotlin.text.a.f50919a);
    }
}
