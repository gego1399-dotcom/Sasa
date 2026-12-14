package A2;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class r implements s {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f581a;

    /* renamed from: b, reason: collision with root package name */
    public float[] f582b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f583c;

    /* renamed from: d, reason: collision with root package name */
    public float[] f584d;

    /* renamed from: e, reason: collision with root package name */
    public double f585e;

    /* renamed from: f, reason: collision with root package name */
    public double f586f;

    /* renamed from: g, reason: collision with root package name */
    public double f587g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f588h;

    public r(u uVar) {
        this.f588h = uVar;
        int i10 = uVar.f604h;
        this.f581a = new float[i10];
        int i11 = i10 * uVar.f598b;
        this.f582b = new float[i11];
        this.f583c = new float[i11];
        this.f584d = new float[i11];
    }

    @Override // A2.s
    public final void a(int i10, ByteBuffer byteBuffer) {
        FloatBuffer asFloatBuffer = byteBuffer.asFloatBuffer();
        float[] fArr = this.f582b;
        u uVar = this.f588h;
        asFloatBuffer.get(fArr, uVar.f606j * uVar.f598b, i10 / 4);
        byteBuffer.position(byteBuffer.position() + i10);
    }

    @Override // A2.s
    public final void b(int i10, ByteBuffer byteBuffer) {
        FloatBuffer asFloatBuffer = byteBuffer.asFloatBuffer();
        float[] fArr = this.f583c;
        u uVar = this.f588h;
        asFloatBuffer.put(fArr, 0, uVar.f598b * i10);
        byteBuffer.position((i10 * 4 * uVar.f598b) + byteBuffer.position());
    }

    @Override // A2.s
    public final void c(int i10, int i11) {
        for (int i12 = 0; i12 < this.f588h.f598b * i11; i12++) {
            this.f582b[i10 + i12] = 0.0f;
        }
    }

    @Override // A2.s
    public final void d(int i10, int i11) {
        u uVar = this.f588h;
        int i12 = uVar.f604h / i11;
        int i13 = uVar.f598b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            double d7 = 0.0d;
            for (int i17 = 0; i17 < i14; i17++) {
                d7 += this.f582b[j0.f.c(i16, i14, i15, i17)];
            }
            this.f581a[i16] = (float) (d7 / i14);
        }
    }

    @Override // A2.s
    public final int e(int i10, int i11, int i12) {
        return s(this.f582b, i10, i11, i12);
    }

    @Override // A2.s
    public final void f(int i10) {
        this.f583c = r(this.f588h.f607k, i10, this.f583c);
    }

    @Override // A2.s
    public final void flush() {
        this.f587g = 0.0d;
        this.f585e = 0.0d;
        this.f586f = 0.0d;
    }

    @Override // A2.s
    public final boolean g() {
        double d7 = this.f585e;
        return d7 != 0.0d && this.f588h.f610p != 0 && this.f586f <= d7 * 3.0d && d7 * 2.0d > this.f587g * 3.0d;
    }

    @Override // A2.s
    public final void h(int i10, int i11, int i12, int i13, int i14) {
        float[] fArr = this.f583c;
        float[] fArr2 = this.f582b;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i12 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i13 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                fArr[i16] = ((fArr2[i17] * i19) + (fArr2[i18] * (i10 - i19))) / i10;
                i16 += i11;
                i18 += i11;
                i17 += i11;
            }
        }
    }

    @Override // A2.s
    public final void i(int i10) {
        this.f582b = r(this.f588h.f606j, i10, this.f582b);
    }

    @Override // A2.s
    public final int j(int i10, int i11) {
        return s(this.f581a, 0, i10, i11);
    }

    @Override // A2.s
    public final void k(int i10, long j10, long j11) {
        int i11 = 0;
        while (true) {
            u uVar = this.f588h;
            int i12 = uVar.f598b;
            if (i11 >= i12) {
                return;
            }
            float[] fArr = this.f583c;
            int i13 = (uVar.f607k * i12) + i11;
            float[] fArr2 = this.f584d;
            int i14 = (i10 * i12) + i11;
            float f6 = fArr2[i14];
            float f10 = fArr2[i14 + i12];
            long j12 = uVar.n * j10;
            long j13 = (r1 + 1) * j11;
            long j14 = j13 - j12;
            fArr[i13] = (((r10 - j14) * f10) + (j14 * f6)) / (j13 - (uVar.m * j11));
            i11++;
        }
    }

    @Override // A2.s
    public final void l() {
        this.f587g = this.f585e;
    }

    @Override // A2.s
    public final Object m() {
        return this.f582b;
    }

    @Override // A2.s
    public final Object n() {
        return this.f583c;
    }

    @Override // A2.s
    public final Object o() {
        return this.f584d;
    }

    @Override // A2.s
    public final void p(int i10) {
        this.f584d = r(this.f588h.f608l, i10, this.f584d);
    }

    @Override // A2.s
    public final int q() {
        return 4;
    }

    public final float[] r(int i10, int i11, float[] fArr) {
        int length = fArr.length;
        int i12 = this.f588h.f598b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? fArr : Arrays.copyOf(fArr, (((i13 * 3) / 2) + i11) * i12);
    }

    public final int s(float[] fArr, int i10, int i11, int i12) {
        int i13 = this.f588h.f598b * i10;
        double d7 = 1.0d;
        int i14 = 0;
        double d8 = 0.0d;
        int i15 = 255;
        int i16 = i11;
        while (i16 <= i12) {
            double d10 = 0.0d;
            for (int i17 = 0; i17 < i16; i17++) {
                d10 += Math.abs(fArr[i13 + i17] - fArr[(i13 + i16) + i17]);
            }
            int i18 = i13;
            double d11 = i16;
            if (i14 * d10 < d7 * d11) {
                i14 = i16;
                d7 = d10;
            }
            if (i15 * d10 > d11 * d8) {
                i15 = i16;
                d8 = d10;
            }
            i16++;
            i13 = i18;
        }
        this.f585e = d7 / i14;
        this.f586f = d8 / i15;
        return i14;
    }
}
