package jf;

import com.google.android.recaptcha.internal.I7;
import kf.C4038a;
import kf.C4039b;
import lf.C4155a;

/* renamed from: jf.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3943b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f50053a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(C4039b c4039b, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12 += 2) {
            int i13 = i10 - i12;
            int i14 = i13;
            while (true) {
                int i15 = i10 + i12;
                if (i14 <= i15) {
                    c4039b.b(i14, i13);
                    c4039b.b(i14, i15);
                    c4039b.b(i13, i14);
                    c4039b.b(i15, i14);
                    i14++;
                }
            }
        }
        int i16 = i10 - i11;
        c4039b.b(i16, i16);
        int i17 = i16 + 1;
        c4039b.b(i17, i16);
        c4039b.b(i16, i17);
        int i18 = i10 + i11;
        c4039b.b(i18, i16);
        c4039b.b(i18, i17);
        c4039b.b(i18, i18 - 1);
    }

    public static C4038a b(C4038a c4038a, int i10, int i11) {
        C4155a c4155a;
        int i12 = c4038a.f50654b / i11;
        if (i11 == 4) {
            c4155a = C4155a.f51428j;
        } else if (i11 == 6) {
            c4155a = C4155a.f51427i;
        } else if (i11 == 8) {
            c4155a = C4155a.f51430l;
        } else if (i11 == 10) {
            c4155a = C4155a.f51426h;
        } else {
            if (i11 != 12) {
                throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i11)));
            }
            c4155a = C4155a.f51425g;
        }
        I7 i72 = new I7(c4155a);
        int i13 = i10 / i11;
        int[] iArr = new int[i13];
        int i14 = c4038a.f50654b / i11;
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                i16 |= c4038a.d((i15 * i11) + i17) ? 1 << ((i11 - i17) - 1) : 0;
            }
            iArr[i15] = i16;
        }
        i72.v(i13 - i12, iArr);
        C4038a c4038a2 = new C4038a();
        c4038a2.b(0, i10 % i11);
        for (int i18 = 0; i18 < i13; i18++) {
            c4038a2.b(iArr[i18], i11);
        }
        return c4038a2;
    }

    public static C4038a c(C4038a c4038a, int i10) {
        C4038a c4038a2 = new C4038a();
        int i11 = c4038a.f50654b;
        int i12 = (1 << i10) - 2;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = 0;
            for (int i15 = 0; i15 < i10; i15++) {
                int i16 = i13 + i15;
                if (i16 >= i11 || c4038a.d(i16)) {
                    i14 |= 1 << ((i10 - 1) - i15);
                }
            }
            int i17 = i14 & i12;
            if (i17 == i12) {
                c4038a2.b(i17, i10);
            } else if (i17 == 0) {
                c4038a2.b(i14 | 1, i10);
            } else {
                c4038a2.b(i14, i10);
                i13 += i10;
            }
            i13--;
            i13 += i10;
        }
        return c4038a2;
    }
}
