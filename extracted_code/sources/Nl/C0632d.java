package Nl;

import Vl.AbstractC1011b;
import Vl.C1019j;
import Vl.C1022m;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Nl.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0632d {

    /* renamed from: c, reason: collision with root package name */
    public final Vl.E f10888c;

    /* renamed from: f, reason: collision with root package name */
    public int f10891f;

    /* renamed from: g, reason: collision with root package name */
    public int f10892g;

    /* renamed from: a, reason: collision with root package name */
    public int f10886a = 4096;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10887b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public C0631c[] f10889d = new C0631c[8];

    /* renamed from: e, reason: collision with root package name */
    public int f10890e = 7;

    public C0632d(u uVar) {
        this.f10888c = AbstractC1011b.c(uVar);
    }

    public final int a(int i10) {
        int i11;
        int i12 = 0;
        if (i10 > 0) {
            int length = this.f10889d.length;
            while (true) {
                length--;
                i11 = this.f10890e;
                if (length < i11 || i10 <= 0) {
                    break;
                }
                C0631c c0631c = this.f10889d[length];
                Intrinsics.checkNotNull(c0631c);
                int i13 = c0631c.f10885c;
                i10 -= i13;
                this.f10892g -= i13;
                this.f10891f--;
                i12++;
            }
            C0631c[] c0631cArr = this.f10889d;
            System.arraycopy(c0631cArr, i11 + 1, c0631cArr, i11 + 1 + i12, this.f10891f);
            this.f10890e += i12;
        }
        return i12;
    }

    public final C1022m b(int i10) {
        if (i10 >= 0) {
            C0631c[] c0631cArr = f.f10901a;
            if (i10 <= c0631cArr.length - 1) {
                return c0631cArr[i10].f10883a;
            }
        }
        int length = this.f10890e + 1 + (i10 - f.f10901a.length);
        if (length >= 0) {
            C0631c[] c0631cArr2 = this.f10889d;
            if (length < c0631cArr2.length) {
                C0631c c0631c = c0631cArr2[length];
                Intrinsics.checkNotNull(c0631c);
                return c0631c.f10883a;
            }
        }
        throw new IOException("Header index too large " + (i10 + 1));
    }

    public final void c(C0631c c0631c) {
        this.f10887b.add(c0631c);
        int i10 = c0631c.f10885c;
        int i11 = this.f10886a;
        if (i10 > i11) {
            ArraysKt.E(0, r7.length, null, this.f10889d);
            this.f10890e = this.f10889d.length - 1;
            this.f10891f = 0;
            this.f10892g = 0;
            return;
        }
        a((this.f10892g + i10) - i11);
        int i12 = this.f10891f + 1;
        C0631c[] c0631cArr = this.f10889d;
        if (i12 > c0631cArr.length) {
            C0631c[] c0631cArr2 = new C0631c[c0631cArr.length * 2];
            System.arraycopy(c0631cArr, 0, c0631cArr2, c0631cArr.length, c0631cArr.length);
            this.f10890e = this.f10889d.length - 1;
            this.f10889d = c0631cArr2;
        }
        int i13 = this.f10890e;
        this.f10890e = i13 - 1;
        this.f10889d[i13] = c0631c;
        this.f10891f++;
        this.f10892g += i10;
    }

    public final C1022m d() {
        Vl.E source = this.f10888c;
        byte readByte = source.readByte();
        byte[] bArr = Hl.b.f6703a;
        int i10 = readByte & 255;
        int i11 = 0;
        boolean z5 = (readByte & 128) == 128;
        long e10 = e(i10, 127);
        if (!z5) {
            return source.X0(e10);
        }
        C1019j c1019j = new C1019j();
        int[] iArr = B.f10862a;
        Intrinsics.d(source, "source");
        E3.g gVar = B.f10864c;
        E3.g gVar2 = gVar;
        int i12 = 0;
        for (long j10 = 0; j10 < e10; j10++) {
            byte readByte2 = source.readByte();
            byte[] bArr2 = Hl.b.f6703a;
            i11 = (i11 << 8) | (readByte2 & 255);
            i12 += 8;
            while (i12 >= 8) {
                E3.g[] gVarArr = (E3.g[]) gVar2.f3801c;
                Intrinsics.checkNotNull(gVarArr);
                gVar2 = gVarArr[(i11 >>> (i12 - 8)) & 255];
                Intrinsics.checkNotNull(gVar2);
                if (((E3.g[]) gVar2.f3801c) == null) {
                    c1019j.v(gVar2.f3799a);
                    i12 -= gVar2.f3800b;
                    gVar2 = gVar;
                } else {
                    i12 -= 8;
                }
            }
        }
        while (i12 > 0) {
            E3.g[] gVarArr2 = (E3.g[]) gVar2.f3801c;
            Intrinsics.checkNotNull(gVarArr2);
            E3.g gVar3 = gVarArr2[(i11 << (8 - i12)) & 255];
            Intrinsics.checkNotNull(gVar3);
            E3.g[] gVarArr3 = (E3.g[]) gVar3.f3801c;
            int i13 = gVar3.f3800b;
            if (gVarArr3 != null || i13 > i12) {
                break;
            }
            c1019j.v(gVar3.f3799a);
            i12 -= i13;
            gVar2 = gVar;
        }
        return c1019j.X0(c1019j.f17162b);
    }

    public final int e(int i10, int i11) {
        int i12 = i10 & i11;
        if (i12 < i11) {
            return i12;
        }
        int i13 = 0;
        while (true) {
            byte readByte = this.f10888c.readByte();
            byte[] bArr = Hl.b.f6703a;
            int i14 = readByte & 255;
            if ((readByte & 128) == 0) {
                return i11 + (i14 << i13);
            }
            i11 += (readByte & Byte.MAX_VALUE) << i13;
            i13 += 7;
        }
    }
}
