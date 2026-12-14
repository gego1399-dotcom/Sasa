package Vl;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: Vl.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1011b {

    /* renamed from: a, reason: collision with root package name */
    public static final C1017h f17137a = new C1017h();

    public static final boolean a(int i10, int i11, int i12, byte[] a2, byte[] b7) {
        Intrinsics.d(a2, "a");
        Intrinsics.d(b7, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a2[i13 + i10] != b7[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static final C b(I i10) {
        Intrinsics.d(i10, "<this>");
        return new C(i10);
    }

    public static final E c(K k10) {
        Intrinsics.d(k10, "<this>");
        return new E(k10);
    }

    public static void d(long j10, C1019j c1019j, int i10, ArrayList arrayList, int i11, int i12, ArrayList arrayList2) {
        int i13;
        int i14;
        ArrayList arrayList3;
        long j11;
        int i15;
        int i16 = i10;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i11 >= i12) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i17 = i11; i17 < i12; i17++) {
            if (((C1022m) arrayList4.get(i17)).c() < i16) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        C1022m c1022m = (C1022m) arrayList.get(i11);
        C1022m c1022m2 = (C1022m) arrayList4.get(i12 - 1);
        if (i16 == c1022m.c()) {
            int intValue = ((Number) arrayList5.get(i11)).intValue();
            int i18 = i11 + 1;
            C1022m c1022m3 = (C1022m) arrayList4.get(i18);
            i13 = i18;
            i14 = intValue;
            c1022m = c1022m3;
        } else {
            i13 = i11;
            i14 = -1;
        }
        if (c1022m.h(i16) == c1022m2.h(i16)) {
            int min = Math.min(c1022m.c(), c1022m2.c());
            int i19 = 0;
            for (int i20 = i16; i20 < min && c1022m.h(i20) == c1022m2.h(i20); i20++) {
                i19++;
            }
            long j12 = 4;
            long j13 = (c1019j.f17162b / j12) + j10 + 2 + i19 + 1;
            c1019j.X(-i19);
            c1019j.X(i14);
            int i21 = i16 + i19;
            while (i16 < i21) {
                c1019j.X(c1022m.h(i16) & 255);
                i16++;
            }
            if (i13 + 1 == i12) {
                if (i21 != ((C1022m) arrayList4.get(i13)).c()) {
                    throw new IllegalStateException("Check failed.");
                }
                c1019j.X(((Number) arrayList5.get(i13)).intValue());
                return;
            } else {
                C1019j c1019j2 = new C1019j();
                c1019j.X(((int) ((c1019j2.f17162b / j12) + j13)) * (-1));
                d(j13, c1019j2, i21, arrayList4, i13, i12, arrayList5);
                c1019j.S(c1019j2);
                return;
            }
        }
        int i22 = 1;
        for (int i23 = i13 + 1; i23 < i12; i23++) {
            if (((C1022m) arrayList4.get(i23 - 1)).h(i16) != ((C1022m) arrayList4.get(i23)).h(i16)) {
                i22++;
            }
        }
        long j14 = 4;
        long j15 = (c1019j.f17162b / j14) + j10 + 2 + (i22 * 2);
        c1019j.X(i22);
        c1019j.X(i14);
        for (int i24 = i13; i24 < i12; i24++) {
            int h6 = ((C1022m) arrayList4.get(i24)).h(i16);
            if (i24 == i13 || h6 != ((C1022m) arrayList4.get(i24 - 1)).h(i16)) {
                c1019j.X(h6 & 255);
            }
        }
        C1019j c1019j3 = new C1019j();
        int i25 = i13;
        while (i25 < i12) {
            byte h10 = ((C1022m) arrayList4.get(i25)).h(i16);
            int i26 = i25 + 1;
            int i27 = i26;
            while (true) {
                if (i27 >= i12) {
                    i27 = i12;
                    break;
                } else if (h10 != ((C1022m) arrayList4.get(i27)).h(i16)) {
                    break;
                } else {
                    i27++;
                }
            }
            if (i26 == i27 && i16 + 1 == ((C1022m) arrayList4.get(i25)).c()) {
                c1019j.X(((Number) arrayList5.get(i25)).intValue());
                arrayList3 = arrayList5;
                j11 = j15;
                i15 = i27;
            } else {
                c1019j.X(((int) ((c1019j3.f17162b / j14) + j15)) * (-1));
                arrayList3 = arrayList5;
                j11 = j15;
                i15 = i27;
                d(j11, c1019j3, i16 + 1, arrayList, i25, i15, arrayList3);
                arrayList4 = arrayList;
            }
            j15 = j11;
            i25 = i15;
            arrayList5 = arrayList3;
        }
        c1019j.S(c1019j3);
    }

    public static final void e(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            StringBuilder n = j0.f.n("size=", j10, " offset=");
            n.append(j11);
            n.append(" byteCount=");
            n.append(j12);
            throw new ArrayIndexOutOfBoundsException(n.toString());
        }
    }

    public static final boolean f(AssertionError assertionError) {
        Logger logger = y.f17196a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? StringsKt.w1(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c8, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Vl.z g(Vl.C1022m... r11) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Vl.AbstractC1011b.g(Vl.m[]):Vl.z");
    }

    public static final C1013d h(Socket socket) {
        Logger logger = y.f17196a;
        J j10 = new J(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.c(outputStream, "getOutputStream(...)");
        return new C1013d(0, j10, new C1013d(1, outputStream, j10));
    }

    public static final C1014e i(InputStream inputStream) {
        Logger logger = y.f17196a;
        Intrinsics.d(inputStream, "<this>");
        return new C1014e(inputStream, new M());
    }

    public static final C1014e j(Socket socket) {
        Logger logger = y.f17196a;
        J j10 = new J(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.c(inputStream, "getInputStream(...)");
        return new C1014e(j10, new C1014e(inputStream, j10));
    }

    public static final String k(int i10) {
        if (i10 == 0) {
            return "0";
        }
        char[] cArr = Wl.b.f18100a;
        int i11 = 0;
        char[] cArr2 = {cArr[(i10 >> 28) & 15], cArr[(i10 >> 24) & 15], cArr[(i10 >> 20) & 15], cArr[(i10 >> 16) & 15], cArr[(i10 >> 12) & 15], cArr[(i10 >> 8) & 15], cArr[(i10 >> 4) & 15], cArr[i10 & 15]};
        while (i11 < 8 && cArr2[i11] == '0') {
            i11++;
        }
        return kotlin.text.p.a1(cArr2, i11, 8);
    }
}
