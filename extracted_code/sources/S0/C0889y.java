package S0;

import com.google.android.recaptcha.internal.A6;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: S0.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0889y {

    /* renamed from: a, reason: collision with root package name */
    public int f14897a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f14898b;

    public C0889y(int i10, int[] iArr) {
        int length = iArr.length;
        if (length == 4) {
            this.f14897a = i10;
            this.f14898b = iArr;
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 44);
            sb2.append(A6.a("Ake3rgkWMjm+UlOd1Tg3PHccqBbIRJQk3bhyKj5k"));
            sb2.append(length);
            sb2.append(A6.a("a0CvvBEaN339T0zNlXk="));
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    public int a(int i10) {
        int i11 = this.f14897a - 1;
        return i11 >= 0 ? this.f14898b[i11] : i10;
    }

    public int b() {
        int[] iArr = this.f14898b;
        int i10 = this.f14897a - 1;
        this.f14897a = i10;
        return iArr[i10];
    }

    public void c(int i10) {
        int[] iArr = this.f14898b;
        if (this.f14897a >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.c(iArr, "copyOf(...)");
            this.f14898b = iArr;
        }
        int i11 = this.f14897a;
        this.f14897a = i11 + 1;
        iArr[i11] = i10;
    }

    public void d(int i10, int i11, int i12) {
        int i13 = this.f14897a;
        int[] iArr = this.f14898b;
        int i14 = i13 + 3;
        if (i14 >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.c(iArr, "copyOf(...)");
            this.f14898b = iArr;
        }
        iArr[i13] = i10 + i12;
        iArr[i13 + 1] = i11 + i12;
        iArr[i13 + 2] = i12;
        this.f14897a = i14;
    }

    public void e(int i10, int i11, int i12, int i13) {
        int i14 = this.f14897a;
        int[] iArr = this.f14898b;
        int i15 = i14 + 4;
        if (i15 >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.c(iArr, "copyOf(...)");
            this.f14898b = iArr;
        }
        iArr[i14] = i10;
        iArr[i14 + 1] = i11;
        iArr[i14 + 2] = i12;
        iArr[i14 + 3] = i13;
        this.f14897a = i15;
    }

    public void f(int i10, int i11) {
        if (i10 < i11) {
            int i12 = i10 - 3;
            for (int i13 = i10; i13 < i11; i13 += 3) {
                int[] iArr = this.f14898b;
                int i14 = iArr[i13];
                int i15 = iArr[i11];
                if (i14 < i15 || (i14 == i15 && iArr[i13 + 1] <= iArr[i11 + 1])) {
                    i12 += 3;
                    g(i12, i13);
                }
            }
            g(i12 + 3, i11);
            f(i10, i12);
            f(i12 + 6, i11);
        }
    }

    public void g(int i10, int i11) {
        int[] iArr = this.f14898b;
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        int i15 = iArr[i13];
        iArr[i13] = iArr[i14];
        iArr[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        int i18 = iArr[i16];
        iArr[i16] = iArr[i17];
        iArr[i17] = i18;
    }

    public void h(int i10, byte[] bArr) {
        C0889y c0889y = this;
        int i11 = 0;
        int i12 = 2055825325;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        char c2 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        char c4 = 0;
        char c10 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i12 != 1173404700) {
            if (i12 == 1523783727) {
                int i25 = (-350379027) + i12;
                i12 += 370337140;
                if (i11 == i22) {
                    i12 = i25;
                }
                c0889y = this;
            } else if (i12 != 2055825325) {
                int[] iArr = c0889y.f14898b;
                i13 += (((i20 << i19) ^ (i20 >>> i21)) + i20) ^ (i11 + iArr[i11 & i18]);
                i11 += i23;
                i20 += (((i13 << i19) ^ (i13 >>> i21)) + i13) ^ (iArr[(i11 >>> i24) & i18] + i11);
                i12 -= 370337140;
            } else {
                i13 = c0889y.f14897a;
                i12 -= 532041598;
                i18 = 3;
                i16 = 255;
                c10 = 7;
                c4 = 6;
                c2 = 2;
                i14 = 24;
                i24 = 11;
                i23 = 1340169305;
                i21 = 5;
                i19 = 4;
                i22 = -64255200;
                i15 = 16;
                i17 = 8;
                i20 = i10;
                i11 = 0;
            }
        }
        bArr[0] = (byte) (i13 >> i14);
        bArr[1] = (byte) ((((i13 >> i15) & i16) << i14) >> i14);
        bArr[c2] = (byte) ((((i13 >> i17) & i16) << i14) >> i14);
        bArr[i18] = (byte) (((i13 & i16) << i14) >> i14);
        bArr[i19] = (byte) (i20 >> i14);
        bArr[i21] = (byte) ((((i20 >> i15) & i16) << i14) >> i14);
        bArr[c4] = (byte) ((((i20 >> i17) & i16) << i14) >> i14);
        bArr[c10] = (byte) (((i20 & i16) << i14) >> i14);
    }

    public C0889y() {
        this.f14898b = new int[10];
    }

    public C0889y(int i10) {
        this.f14898b = new int[i10];
    }
}
