package Nl;

import Vl.C1022m;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final C1022m f10903a;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f10904b;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f10905c;

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f10906d;

    static {
        C1022m c1022m = C1022m.f17163d;
        f10903a = C5200d.f("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f10904b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f10905c = new String[64];
        String[] strArr = new String[256];
        for (int i10 = 0; i10 < 256; i10++) {
            String binaryString = Integer.toBinaryString(i10);
            Intrinsics.c(binaryString, "toBinaryString(it)");
            strArr[i10] = kotlin.text.p.j1(Hl.b.i("%8s", binaryString), ' ', '0');
        }
        f10906d = strArr;
        String[] strArr2 = f10905c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i11 = iArr[0];
        strArr2[i11 | 8] = A.B.q(new StringBuilder(), strArr2[i11], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = f10905c;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i14]);
            sb2.append('|');
            strArr3[i15 | 8] = A.B.q(sb2, strArr3[i13], "|PADDED");
        }
        int length = f10905c.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr4 = f10905c;
            if (strArr4[i16] == null) {
                strArr4[i16] = f10906d[i16];
            }
        }
    }

    public static String a(boolean z5, int i10, int i11, int i12, int i13) {
        String str;
        String str2;
        String[] strArr = f10904b;
        String i14 = i12 < strArr.length ? strArr[i12] : Hl.b.i("0x%02x", Integer.valueOf(i12));
        if (i13 == 0) {
            str = "";
        } else {
            String[] strArr2 = f10906d;
            if (i12 != 2 && i12 != 3) {
                if (i12 == 4 || i12 == 6) {
                    str = i13 == 1 ? "ACK" : strArr2[i13];
                } else if (i12 != 7 && i12 != 8) {
                    String[] strArr3 = f10905c;
                    if (i13 < strArr3.length) {
                        str2 = strArr3[i13];
                        Intrinsics.checkNotNull(str2);
                    } else {
                        str2 = strArr2[i13];
                    }
                    str = (i12 != 5 || (i13 & 4) == 0) ? (i12 != 0 || (i13 & 32) == 0) ? str2 : kotlin.text.p.k1(str2, "PRIORITY", "COMPRESSED") : kotlin.text.p.k1(str2, "HEADERS", "PUSH_PROMISE");
                }
            }
            str = strArr2[i13];
        }
        return Hl.b.i("%s 0x%08x %5d %-13s %s", z5 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), i14, str);
    }
}
