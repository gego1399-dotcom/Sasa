package Nl;

import Vl.C1019j;
import Vl.C1022m;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Nl.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0633e {

    /* renamed from: a, reason: collision with root package name */
    public final C1019j f10893a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10895c;

    /* renamed from: g, reason: collision with root package name */
    public int f10899g;

    /* renamed from: h, reason: collision with root package name */
    public int f10900h;

    /* renamed from: b, reason: collision with root package name */
    public int f10894b = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f10896d = 4096;

    /* renamed from: e, reason: collision with root package name */
    public C0631c[] f10897e = new C0631c[8];

    /* renamed from: f, reason: collision with root package name */
    public int f10898f = 7;

    public C0633e(C1019j c1019j) {
        this.f10893a = c1019j;
    }

    public final void a(int i10) {
        int i11;
        if (i10 > 0) {
            int length = this.f10897e.length - 1;
            int i12 = 0;
            while (true) {
                i11 = this.f10898f;
                if (length < i11 || i10 <= 0) {
                    break;
                }
                C0631c c0631c = this.f10897e[length];
                Intrinsics.checkNotNull(c0631c);
                i10 -= c0631c.f10885c;
                int i13 = this.f10900h;
                C0631c c0631c2 = this.f10897e[length];
                Intrinsics.checkNotNull(c0631c2);
                this.f10900h = i13 - c0631c2.f10885c;
                this.f10899g--;
                i12++;
                length--;
            }
            C0631c[] c0631cArr = this.f10897e;
            int i14 = i11 + 1;
            System.arraycopy(c0631cArr, i14, c0631cArr, i14 + i12, this.f10899g);
            C0631c[] c0631cArr2 = this.f10897e;
            int i15 = this.f10898f + 1;
            Arrays.fill(c0631cArr2, i15, i15 + i12, (Object) null);
            this.f10898f += i12;
        }
    }

    public final void b(C0631c c0631c) {
        int i10 = c0631c.f10885c;
        int i11 = this.f10896d;
        if (i10 > i11) {
            C0631c[] c0631cArr = this.f10897e;
            ArraysKt.E(0, c0631cArr.length, null, c0631cArr);
            this.f10898f = this.f10897e.length - 1;
            this.f10899g = 0;
            this.f10900h = 0;
            return;
        }
        a((this.f10900h + i10) - i11);
        int i12 = this.f10899g + 1;
        C0631c[] c0631cArr2 = this.f10897e;
        if (i12 > c0631cArr2.length) {
            C0631c[] c0631cArr3 = new C0631c[c0631cArr2.length * 2];
            System.arraycopy(c0631cArr2, 0, c0631cArr3, c0631cArr2.length, c0631cArr2.length);
            this.f10898f = this.f10897e.length - 1;
            this.f10897e = c0631cArr3;
        }
        int i13 = this.f10898f;
        this.f10898f = i13 - 1;
        this.f10897e[i13] = c0631c;
        this.f10899g++;
        this.f10900h += i10;
    }

    public final void c(C1022m data) {
        Intrinsics.d(data, "data");
        int[] iArr = B.f10862a;
        int c2 = data.c();
        long j10 = 0;
        long j11 = 0;
        for (int i10 = 0; i10 < c2; i10++) {
            byte h6 = data.h(i10);
            byte[] bArr = Hl.b.f6703a;
            j11 += B.f10863b[h6 & 255];
        }
        int i11 = (int) ((j11 + 7) >> 3);
        int c4 = data.c();
        C1019j c1019j = this.f10893a;
        if (i11 >= c4) {
            e(data.c(), 127, 0);
            c1019j.u(data);
            return;
        }
        C1019j c1019j2 = new C1019j();
        int[] iArr2 = B.f10862a;
        int c10 = data.c();
        int i12 = 0;
        for (int i13 = 0; i13 < c10; i13++) {
            byte h10 = data.h(i13);
            byte[] bArr2 = Hl.b.f6703a;
            int i14 = h10 & 255;
            int i15 = B.f10862a[i14];
            byte b7 = B.f10863b[i14];
            j10 = (j10 << b7) | i15;
            i12 += b7;
            while (i12 >= 8) {
                i12 -= 8;
                c1019j2.v((int) (j10 >> i12));
            }
        }
        if (i12 > 0) {
            c1019j2.v((int) ((j10 << (8 - i12)) | (255 >>> i12)));
        }
        C1022m X02 = c1019j2.X0(c1019j2.f17162b);
        e(X02.c(), 127, 128);
        c1019j.u(X02);
    }

    public final void d(ArrayList arrayList) {
        int i10;
        int i11;
        if (this.f10895c) {
            int i12 = this.f10894b;
            if (i12 < this.f10896d) {
                e(i12, 31, 32);
            }
            this.f10895c = false;
            this.f10894b = Integer.MAX_VALUE;
            e(this.f10896d, 31, 32);
        }
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            C0631c c0631c = (C0631c) arrayList.get(i13);
            C1022m p10 = c0631c.f10883a.p();
            C1022m c1022m = c0631c.f10884b;
            Integer num = (Integer) f.f10902b.get(p10);
            if (num != null) {
                int intValue = num.intValue();
                i11 = intValue + 1;
                if (2 <= i11 && i11 < 8) {
                    C0631c[] c0631cArr = f.f10901a;
                    if (Intrinsics.areEqual(c0631cArr[intValue].f10884b, c1022m)) {
                        i10 = i11;
                    } else if (Intrinsics.areEqual(c0631cArr[i11].f10884b, c1022m)) {
                        i11 = intValue + 2;
                        i10 = i11;
                    }
                }
                i10 = i11;
                i11 = -1;
            } else {
                i10 = -1;
                i11 = -1;
            }
            if (i11 == -1) {
                int i14 = this.f10898f + 1;
                int length = this.f10897e.length;
                while (true) {
                    if (i14 >= length) {
                        break;
                    }
                    C0631c c0631c2 = this.f10897e[i14];
                    Intrinsics.checkNotNull(c0631c2);
                    if (Intrinsics.areEqual(c0631c2.f10883a, p10)) {
                        C0631c c0631c3 = this.f10897e[i14];
                        Intrinsics.checkNotNull(c0631c3);
                        if (Intrinsics.areEqual(c0631c3.f10884b, c1022m)) {
                            i11 = f.f10901a.length + (i14 - this.f10898f);
                            break;
                        } else if (i10 == -1) {
                            i10 = (i14 - this.f10898f) + f.f10901a.length;
                        }
                    }
                    i14++;
                }
            }
            if (i11 != -1) {
                e(i11, 127, 128);
            } else if (i10 == -1) {
                this.f10893a.v(64);
                c(p10);
                c(c1022m);
                b(c0631c);
            } else {
                C1022m prefix = C0631c.f10877d;
                p10.getClass();
                Intrinsics.d(prefix, "prefix");
                if (!p10.k(0, prefix, prefix.c()) || Intrinsics.areEqual(C0631c.f10882i, p10)) {
                    e(i10, 63, 64);
                    c(c1022m);
                    b(c0631c);
                } else {
                    e(i10, 15, 0);
                    c(c1022m);
                }
            }
        }
    }

    public final void e(int i10, int i11, int i12) {
        C1019j c1019j = this.f10893a;
        if (i10 < i11) {
            c1019j.v(i10 | i12);
            return;
        }
        c1019j.v(i12 | i11);
        int i13 = i10 - i11;
        while (i13 >= 128) {
            c1019j.v(128 | (i13 & 127));
            i13 >>>= 7;
        }
        c1019j.v(i13);
    }
}
