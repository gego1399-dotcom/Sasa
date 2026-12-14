package A2;

import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class t implements s {

    /* renamed from: a, reason: collision with root package name */
    public final short[] f589a;

    /* renamed from: b, reason: collision with root package name */
    public short[] f590b;

    /* renamed from: c, reason: collision with root package name */
    public short[] f591c;

    /* renamed from: d, reason: collision with root package name */
    public short[] f592d;

    /* renamed from: e, reason: collision with root package name */
    public int f593e;

    /* renamed from: f, reason: collision with root package name */
    public int f594f;

    /* renamed from: g, reason: collision with root package name */
    public int f595g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f596h;

    public t(u uVar) {
        this.f596h = uVar;
        int i10 = uVar.f604h;
        this.f589a = new short[i10];
        int i11 = i10 * uVar.f598b;
        this.f590b = new short[i11];
        this.f591c = new short[i11];
        this.f592d = new short[i11];
    }

    @Override // A2.s
    public final void a(int i10, ByteBuffer byteBuffer) {
        ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = this.f590b;
        u uVar = this.f596h;
        asShortBuffer.get(sArr, uVar.f606j * uVar.f598b, i10 / 2);
        byteBuffer.position(byteBuffer.position() + i10);
    }

    @Override // A2.s
    public final void b(int i10, ByteBuffer byteBuffer) {
        ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = this.f591c;
        u uVar = this.f596h;
        asShortBuffer.put(sArr, 0, uVar.f598b * i10);
        byteBuffer.position((i10 * 2 * uVar.f598b) + byteBuffer.position());
    }

    @Override // A2.s
    public final void c(int i10, int i11) {
        for (int i12 = 0; i12 < this.f596h.f598b * i11; i12++) {
            this.f590b[i10 + i12] = 0;
        }
    }

    @Override // A2.s
    public final void d(int i10, int i11) {
        short[] sArr = this.f590b;
        u uVar = this.f596h;
        int i12 = uVar.f604h / i11;
        int i13 = uVar.f598b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[j0.f.c(i16, i14, i15, i18)];
            }
            this.f589a[i16] = (short) (i17 / i14);
        }
    }

    @Override // A2.s
    public final int e(int i10, int i11, int i12) {
        return s(this.f590b, i10, i11, i12);
    }

    @Override // A2.s
    public final void f(int i10) {
        this.f591c = r(this.f591c, this.f596h.f607k, i10);
    }

    @Override // A2.s
    public final void flush() {
        this.f595g = 0;
        this.f593e = 0;
        this.f594f = 0;
    }

    @Override // A2.s
    public final boolean g() {
        int i10 = this.f593e;
        return i10 != 0 && this.f596h.f610p != 0 && this.f594f <= i10 * 3 && i10 * 2 > this.f595g * 3;
    }

    @Override // A2.s
    public final void h(int i10, int i11, int i12, int i13, int i14) {
        short[] sArr = this.f591c;
        short[] sArr2 = this.f590b;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i12 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i13 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i16] = (short) (((sArr2[i17] * i19) + ((i10 - i19) * sArr2[i18])) / i10);
                i16 += i11;
                i18 += i11;
                i17 += i11;
            }
        }
    }

    @Override // A2.s
    public final void i(int i10) {
        this.f590b = r(this.f590b, this.f596h.f606j, i10);
    }

    @Override // A2.s
    public final int j(int i10, int i11) {
        return s(this.f589a, 0, i10, i11);
    }

    @Override // A2.s
    public final void k(int i10, long j10, long j11) {
        int i11 = 0;
        while (true) {
            u uVar = this.f596h;
            int i12 = uVar.f598b;
            if (i11 >= i12) {
                return;
            }
            short[] sArr = this.f591c;
            int i13 = (uVar.f607k * i12) + i11;
            short[] sArr2 = this.f592d;
            int i14 = (i10 * i12) + i11;
            short s6 = sArr2[i14];
            short s10 = sArr2[i14 + i12];
            long j12 = uVar.n * j10;
            long j13 = (r1 + 1) * j11;
            long j14 = j13 - j12;
            long j15 = j13 - (uVar.m * j11);
            sArr[i13] = (short) ((((j15 - j14) * s10) + (s6 * j14)) / j15);
            i11++;
        }
    }

    @Override // A2.s
    public final void l() {
        this.f595g = this.f593e;
    }

    @Override // A2.s
    public final Object m() {
        return this.f590b;
    }

    @Override // A2.s
    public final Object n() {
        return this.f591c;
    }

    @Override // A2.s
    public final Object o() {
        return this.f592d;
    }

    @Override // A2.s
    public final void p(int i10) {
        this.f592d = r(this.f592d, this.f596h.f608l, i10);
    }

    @Override // A2.s
    public final int q() {
        return 2;
    }

    public final short[] r(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.f596h.f598b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    public final int s(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f596h.f598b;
        int i14 = 255;
        int i15 = 1;
        int i16 = 0;
        int i17 = 0;
        while (i11 <= i12) {
            int i18 = 0;
            for (int i19 = 0; i19 < i11; i19++) {
                i18 += Math.abs(sArr[i13 + i19] - sArr[(i13 + i11) + i19]);
            }
            if (i18 * i16 < i15 * i11) {
                i16 = i11;
                i15 = i18;
            }
            if (i18 * i14 > i17 * i11) {
                i14 = i11;
                i17 = i18;
            }
            i11++;
        }
        this.f593e = i15 / i16;
        this.f594f = i17 / i14;
        return i16;
    }
}
