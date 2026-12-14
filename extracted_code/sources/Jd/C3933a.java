package jd;

import A.B;
import Rd.A0;
import java.math.RoundingMode;
import java.util.Arrays;

/* renamed from: jd.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3933a {

    /* renamed from: a, reason: collision with root package name */
    public final String f50035a;

    /* renamed from: b, reason: collision with root package name */
    public final char[] f50036b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50037c;

    /* renamed from: d, reason: collision with root package name */
    public final int f50038d;

    /* renamed from: e, reason: collision with root package name */
    public final int f50039e;

    /* renamed from: f, reason: collision with root package name */
    public final int f50040f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f50041g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f50042h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f50043i;

    public C3933a(String str, char[] cArr, byte[] bArr, boolean z5) {
        str.getClass();
        this.f50035a = str;
        cArr.getClass();
        this.f50036b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            int N4 = io.sentry.config.a.N(length);
            this.f50038d = N4;
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(N4);
            int i10 = 1 << (3 - numberOfTrailingZeros);
            this.f50039e = i10;
            this.f50040f = N4 >> numberOfTrailingZeros;
            this.f50037c = cArr.length - 1;
            this.f50041g = bArr;
            boolean[] zArr = new boolean[i10];
            for (int i11 = 0; i11 < this.f50040f; i11++) {
                int i12 = this.f50038d;
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                zArr[io.sentry.config.a.A(i11 * 8, i12)] = true;
            }
            this.f50042h = zArr;
            this.f50043i = z5;
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e10);
        }
    }

    public final int a(char c2) {
        if (c2 > 127) {
            throw new C3936d("Unrecognized character: 0x" + Integer.toHexString(c2));
        }
        byte b7 = this.f50041g[c2];
        if (b7 != -1) {
            return b7;
        }
        if (c2 <= ' ' || c2 == 127) {
            throw new C3936d("Unrecognized character: 0x" + Integer.toHexString(c2));
        }
        throw new C3936d("Unrecognized character: " + c2);
    }

    public final C3933a b() {
        if (this.f50043i) {
            return this;
        }
        byte[] bArr = this.f50041g;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        int i10 = 65;
        while (true) {
            if (i10 > 90) {
                return new C3933a(B.q(new StringBuilder(), this.f50035a, ".ignoreCase()"), this.f50036b, copyOf, true);
            }
            int i11 = i10 | 32;
            byte b7 = bArr[i10];
            byte b8 = bArr[i11];
            if (b7 == -1) {
                copyOf[i10] = b8;
            } else {
                boolean z5 = b8 == -1;
                char c2 = (char) i10;
                char c4 = (char) i11;
                if (!z5) {
                    throw new IllegalStateException(A0.C("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c2), Character.valueOf(c4)));
                }
                copyOf[i11] = b7;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3933a)) {
            return false;
        }
        C3933a c3933a = (C3933a) obj;
        return this.f50043i == c3933a.f50043i && Arrays.equals(this.f50036b, c3933a.f50036b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f50036b) + (this.f50043i ? 1231 : 1237);
    }

    public final String toString() {
        return this.f50035a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C3933a(java.lang.String r9, char[] r10) {
        /*
            r8 = this;
            r0 = 128(0x80, float:1.794E-43)
            byte[] r1 = new byte[r0]
            r2 = -1
            java.util.Arrays.fill(r1, r2)
            r3 = 0
            r4 = r3
        La:
            int r5 = r10.length
            if (r4 >= r5) goto L4d
            char r5 = r10[r4]
            r6 = 1
            if (r5 >= r0) goto L14
            r7 = r6
            goto L15
        L14:
            r7 = r3
        L15:
            if (r7 == 0) goto L39
            r7 = r1[r5]
            if (r7 != r2) goto L1c
            goto L1d
        L1c:
            r6 = r3
        L1d:
            if (r6 == 0) goto L25
            byte r6 = (byte) r4
            r1[r5] = r6
            int r4 = r4 + 1
            goto La
        L25:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.Character r10 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "Duplicate character: %s"
            java.lang.String r10 = Rd.A0.C(r0, r10)
            r9.<init>(r10)
            throw r9
        L39:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.Character r10 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "Non-ASCII character: %s"
            java.lang.String r10 = Rd.A0.C(r0, r10)
            r9.<init>(r10)
            throw r9
        L4d:
            r8.<init>(r9, r10, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jd.C3933a.<init>(java.lang.String, char[]):void");
    }
}
