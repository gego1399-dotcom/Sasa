package K2;

import Rd.A0;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class U extends A2.q {
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f8951o;

    /* renamed from: p, reason: collision with root package name */
    public int f8952p;

    /* renamed from: q, reason: collision with root package name */
    public long f8953q;

    /* renamed from: s, reason: collision with root package name */
    public byte[] f8955s;

    /* renamed from: v, reason: collision with root package name */
    public byte[] f8957v;

    /* renamed from: r, reason: collision with root package name */
    public int f8954r = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f8956t = 0;
    public int u = 0;

    /* renamed from: l, reason: collision with root package name */
    public final long f8950l = 100000;

    /* renamed from: i, reason: collision with root package name */
    public final float f8947i = 0.2f;
    public final long m = 2000000;

    /* renamed from: k, reason: collision with root package name */
    public final int f8949k = 10;

    /* renamed from: j, reason: collision with root package name */
    public final short f8948j = 1024;

    public U() {
        byte[] bArr = C2.P.f2294b;
        this.f8955s = bArr;
        this.f8957v = bArr;
    }

    @Override // A2.q
    public final A2.m a(A2.m mVar) {
        if (mVar.f569c == 2) {
            return mVar.f567a == -1 ? A2.m.f566e : mVar;
        }
        throw new A2.o(mVar);
    }

    @Override // A2.q
    public final void b() {
        if (i()) {
            int i10 = this.f574b.f568b * 2;
            this.n = i10;
            int i11 = ((((int) ((this.f8950l * r0.f567a) / 1000000)) / 2) / i10) * i10 * 2;
            if (this.f8955s.length != i11) {
                this.f8955s = new byte[i11];
                this.f8957v = new byte[i11];
            }
        }
        this.f8952p = 0;
        this.f8953q = 0L;
        this.f8954r = 0;
        this.f8956t = 0;
        this.u = 0;
    }

    @Override // A2.q
    public final void c() {
        if (this.u > 0) {
            g(true);
            this.f8954r = 0;
        }
    }

    @Override // A2.q
    public final void d() {
        this.f8951o = false;
        byte[] bArr = C2.P.f2294b;
        this.f8955s = bArr;
        this.f8957v = bArr;
    }

    public final int f(int i10) {
        int length = ((((int) ((this.m * this.f574b.f567a) / 1000000)) - this.f8954r) * this.n) - (this.f8955s.length / 2);
        P4.y.x(length >= 0);
        int min = (int) Math.min((i10 * this.f8947i) + 0.5f, length);
        int i11 = this.n;
        return (min / i11) * i11;
    }

    public final void g(boolean z5) {
        int length;
        int f6;
        int i10 = this.u;
        byte[] bArr = this.f8955s;
        if (i10 == bArr.length || z5) {
            if (this.f8954r == 0) {
                if (z5) {
                    h(i10, 3);
                    length = i10;
                } else {
                    P4.y.x(i10 >= bArr.length / 2);
                    length = this.f8955s.length / 2;
                    h(length, 0);
                }
                f6 = length;
            } else if (z5) {
                int length2 = i10 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int f10 = f(length2) + (this.f8955s.length / 2);
                h(f10, 2);
                f6 = f10;
                length = length3;
            } else {
                length = i10 - (bArr.length / 2);
                f6 = f(length);
                h(f6, 1);
            }
            if (!(length % this.n == 0)) {
                throw new IllegalStateException(A0.C("bytesConsumed is not aligned to frame size: %s", Integer.valueOf(length)));
            }
            P4.y.x(i10 >= f6);
            this.u -= length;
            int i11 = this.f8956t + length;
            this.f8956t = i11;
            this.f8956t = i11 % this.f8955s.length;
            this.f8954r = (f6 / this.n) + this.f8954r;
            this.f8953q += (length - f6) / r2;
        }
    }

    public final void h(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        P4.y.k(this.u >= i10);
        if (i11 == 2) {
            int i12 = this.f8956t;
            int i13 = this.u;
            int i14 = i12 + i13;
            byte[] bArr = this.f8955s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, i14 - i10, this.f8957v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f8957v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f8957v, 0, i15);
                    System.arraycopy(this.f8955s, 0, this.f8957v, i15, length);
                }
            }
        } else {
            int i16 = this.f8956t;
            int i17 = i16 + i10;
            byte[] bArr2 = this.f8955s;
            if (i17 <= bArr2.length) {
                System.arraycopy(bArr2, i16, this.f8957v, 0, i10);
            } else {
                int length2 = bArr2.length - i16;
                System.arraycopy(bArr2, i16, this.f8957v, 0, length2);
                System.arraycopy(this.f8955s, 0, this.f8957v, length2, i10 - length2);
            }
        }
        P4.y.f(i10, "sizeToOutput is not aligned to frame size: %s", i10 % this.n == 0);
        P4.y.x(this.f8956t < this.f8955s.length);
        byte[] bArr3 = this.f8957v;
        P4.y.f(i10, "byteOutput size is not aligned to frame size %s", i10 % this.n == 0);
        if (i11 != 3) {
            for (int i18 = 0; i18 < i10; i18 += 2) {
                int i19 = i18 + 1;
                int i20 = (bArr3[i19] << 8) | (bArr3[i18] & 255);
                int i21 = this.f8949k;
                if (i11 == 0) {
                    i21 = ((((i18 * 1000) / (i10 - 1)) * (i21 - 100)) / 1000) + 100;
                } else if (i11 == 2) {
                    i21 += (((i18 * 1000) * (100 - i21)) / (i10 - 1)) / 1000;
                }
                int i22 = (i20 * i21) / 100;
                if (i22 >= 32767) {
                    bArr3[i18] = -1;
                    bArr3[i19] = Byte.MAX_VALUE;
                } else if (i22 <= -32768) {
                    bArr3[i18] = 0;
                    bArr3[i19] = Byte.MIN_VALUE;
                } else {
                    bArr3[i18] = (byte) (i22 & 255);
                    bArr3[i19] = (byte) (i22 >> 8);
                }
            }
        }
        e(i10).put(bArr3, 0, i10).flip();
    }

    @Override // A2.q, A2.p
    public final boolean i() {
        return super.i() && this.f8951o;
    }

    @Override // A2.p
    public final void l(ByteBuffer byteBuffer) {
        int limit;
        int position;
        while (byteBuffer.hasRemaining() && !this.f579g.hasRemaining()) {
            int i10 = this.f8952p;
            short s6 = this.f8948j;
            if (i10 == 0) {
                int limit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit2, byteBuffer.position() + this.f8955s.length));
                int limit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit3 < byteBuffer.position()) {
                        position = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(limit3) << 8) | (byteBuffer.get(limit3 - 1) & 255)) > s6) {
                        int i11 = this.n;
                        position = Rh.C.c(limit3, i11, i11, i11);
                        break;
                    }
                    limit3 -= 2;
                }
                if (position == byteBuffer.position()) {
                    this.f8952p = 1;
                } else {
                    byteBuffer.limit(Math.min(position, byteBuffer.capacity()));
                    e(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(limit2);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException();
                }
                P4.y.x(this.f8956t < this.f8955s.length);
                int limit4 = byteBuffer.limit();
                int position2 = byteBuffer.position() + 1;
                while (true) {
                    if (position2 >= byteBuffer.limit()) {
                        limit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(position2) << 8) | (byteBuffer.get(position2 - 1) & 255)) > s6) {
                        int i12 = this.n;
                        limit = (position2 / i12) * i12;
                        break;
                    }
                    position2 += 2;
                }
                int position3 = limit - byteBuffer.position();
                int i13 = this.f8956t;
                int i14 = this.u;
                int i15 = i13 + i14;
                byte[] bArr = this.f8955s;
                if (i15 < bArr.length) {
                    i13 = bArr.length;
                } else {
                    i15 = i14 - (bArr.length - i13);
                }
                int i16 = i13 - i15;
                boolean z5 = limit < limit4;
                int min = Math.min(position3, i16);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuffer.get(this.f8955s, i15, min);
                int i17 = this.u + min;
                this.u = i17;
                P4.y.x(i17 <= this.f8955s.length);
                boolean z6 = z5 && position3 < i16;
                g(z6);
                if (z6) {
                    this.f8952p = 0;
                    this.f8954r = 0;
                }
                byteBuffer.limit(limit4);
            }
        }
    }
}
