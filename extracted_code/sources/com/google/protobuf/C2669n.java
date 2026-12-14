package com.google.protobuf;

import java.nio.ByteBuffer;

/* renamed from: com.google.protobuf.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2669n extends AbstractC2671o {

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f33481c;

    /* renamed from: d, reason: collision with root package name */
    public final long f33482d;

    /* renamed from: e, reason: collision with root package name */
    public long f33483e;

    /* renamed from: f, reason: collision with root package name */
    public long f33484f;

    /* renamed from: g, reason: collision with root package name */
    public final long f33485g;

    /* renamed from: h, reason: collision with root package name */
    public int f33486h;

    /* renamed from: i, reason: collision with root package name */
    public int f33487i;

    /* renamed from: j, reason: collision with root package name */
    public int f33488j = Integer.MAX_VALUE;

    public C2669n(ByteBuffer byteBuffer, boolean z5) {
        this.f33481c = byteBuffer;
        long j10 = N0.f33398c.j(N0.f33402g, byteBuffer);
        this.f33482d = j10;
        this.f33483e = byteBuffer.limit() + j10;
        long position = j10 + byteBuffer.position();
        this.f33484f = position;
        this.f33485g = position;
    }

    public static boolean D() {
        return N0.f33399d;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int A() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long B() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final boolean C(int i10) {
        int z5;
        int i11 = i10 & 7;
        int i12 = 0;
        if (i11 == 0) {
            if (((int) (this.f33483e - this.f33484f)) >= 10) {
                while (i12 < 10) {
                    long j10 = this.f33484f;
                    this.f33484f = j10 + 1;
                    if (N0.f33398c.e(j10) < 0) {
                        i12++;
                    }
                }
                throw W.d();
            }
            while (i12 < 10) {
                long j11 = this.f33484f;
                if (j11 == this.f33483e) {
                    throw W.g();
                }
                this.f33484f = j11 + 1;
                if (N0.f33398c.e(j11) < 0) {
                    i12++;
                }
            }
            throw W.d();
            return true;
        }
        if (i11 == 1) {
            K(8);
            return true;
        }
        if (i11 == 2) {
            K(G());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw W.c();
            }
            K(4);
            return true;
        }
        do {
            z5 = z();
            if (z5 == 0) {
                break;
            }
        } while (C(z5));
        a(((i10 >>> 3) << 3) | 4);
        return true;
    }

    public final int E() {
        long j10 = this.f33484f;
        if (this.f33483e - j10 < 4) {
            throw W.g();
        }
        this.f33484f = 4 + j10;
        M0 m02 = N0.f33398c;
        return ((m02.e(j10 + 3) & 255) << 24) | (m02.e(j10) & 255) | ((m02.e(1 + j10) & 255) << 8) | ((m02.e(2 + j10) & 255) << 16);
    }

    public final long F() {
        long j10 = this.f33484f;
        if (this.f33483e - j10 < 8) {
            throw W.g();
        }
        this.f33484f = 8 + j10;
        M0 m02 = N0.f33398c;
        return ((m02.e(j10 + 7) & 255) << 56) | (m02.e(j10) & 255) | ((m02.e(1 + j10) & 255) << 8) | ((m02.e(2 + j10) & 255) << 16) | ((m02.e(3 + j10) & 255) << 24) | ((m02.e(4 + j10) & 255) << 32) | ((m02.e(5 + j10) & 255) << 40) | ((m02.e(6 + j10) & 255) << 48);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r4.e(r8) < 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int G() {
        /*
            r12 = this;
            long r0 = r12.f33484f
            long r2 = r12.f33483e
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L93
        La:
            r2 = 1
            long r2 = r2 + r0
            com.google.protobuf.M0 r4 = com.google.protobuf.N0.f33398c
            byte r5 = r4.e(r0)
            if (r5 < 0) goto L18
            r12.f33484f = r2
            return r5
        L18:
            long r6 = r12.f33483e
            long r6 = r6 - r2
            r8 = 9
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto L23
            goto L93
        L23:
            r6 = 2
            long r6 = r6 + r0
            byte r2 = r4.e(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r5
            if (r2 >= 0) goto L33
            r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
            goto La0
        L33:
            r10 = 3
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r3 = r3 << 14
            r2 = r2 ^ r3
            if (r2 < 0) goto L43
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L41:
            r6 = r10
            goto La0
        L43:
            r5 = 4
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L55
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto La0
        L55:
            r10 = 5
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r5 = r3 << 28
            r2 = r2 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r5
            if (r3 >= 0) goto L9e
            r5 = 6
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            r10 = 7
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9e
            r5 = 8
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            long r8 = r8 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9b
            r5 = 10
            long r6 = r0 + r5
            byte r0 = r4.e(r8)
            if (r0 >= 0) goto L99
        L93:
            long r0 = r12.I()
            int r0 = (int) r0
            return r0
        L99:
            r0 = r2
            goto La0
        L9b:
            r0 = r2
            r6 = r8
            goto La0
        L9e:
            r0 = r2
            goto L41
        La0:
            r12.f33484f = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2669n.G():int");
    }

    public final long H() {
        long j10;
        long j11;
        long j12;
        int i10;
        long j13 = this.f33484f;
        if (this.f33483e != j13) {
            long j14 = 1 + j13;
            M0 m02 = N0.f33398c;
            byte e10 = m02.e(j13);
            if (e10 >= 0) {
                this.f33484f = j14;
                return e10;
            }
            if (this.f33483e - j14 >= 9) {
                long j15 = 2 + j13;
                int e11 = (m02.e(j14) << 7) ^ e10;
                if (e11 >= 0) {
                    long j16 = 3 + j13;
                    int e12 = e11 ^ (m02.e(j15) << 14);
                    if (e12 >= 0) {
                        j10 = e12 ^ 16256;
                    } else {
                        j15 = j13 + 4;
                        int e13 = e12 ^ (m02.e(j16) << 21);
                        if (e13 < 0) {
                            i10 = (-2080896) ^ e13;
                        } else {
                            j16 = 5 + j13;
                            long e14 = e13 ^ (m02.e(j15) << 28);
                            if (e14 < 0) {
                                long j17 = 6 + j13;
                                long e15 = e14 ^ (m02.e(j16) << 35);
                                if (e15 < 0) {
                                    j11 = -34093383808L;
                                } else {
                                    j16 = 7 + j13;
                                    e14 = e15 ^ (m02.e(j17) << 42);
                                    if (e14 >= 0) {
                                        j12 = 4363953127296L;
                                    } else {
                                        j17 = 8 + j13;
                                        e15 = e14 ^ (m02.e(j16) << 49);
                                        if (e15 >= 0) {
                                            long j18 = j13 + 9;
                                            long e16 = (e15 ^ (m02.e(j17) << 56)) ^ 71499008037633920L;
                                            if (e16 < 0) {
                                                long j19 = j13 + 10;
                                                if (m02.e(j18) >= 0) {
                                                    j15 = j19;
                                                    j10 = e16;
                                                }
                                            } else {
                                                j10 = e16;
                                                j15 = j18;
                                            }
                                            this.f33484f = j15;
                                            return j10;
                                        }
                                        j11 = -558586000294016L;
                                    }
                                }
                                j10 = j11 ^ e15;
                                j15 = j17;
                                this.f33484f = j15;
                                return j10;
                            }
                            j12 = 266354560;
                            j10 = j12 ^ e14;
                        }
                    }
                    j15 = j16;
                    this.f33484f = j15;
                    return j10;
                }
                i10 = e11 ^ (-128);
                j10 = i10;
                this.f33484f = j15;
                return j10;
            }
        }
        return I();
    }

    public final long I() {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            long j11 = this.f33484f;
            if (j11 == this.f33483e) {
                throw W.g();
            }
            this.f33484f = 1 + j11;
            j10 |= (r3 & Byte.MAX_VALUE) << i10;
            if ((N0.f33398c.e(j11) & 128) == 0) {
                return j10;
            }
        }
        throw W.d();
    }

    public final void J() {
        long j10 = this.f33483e + this.f33486h;
        this.f33483e = j10;
        int i10 = (int) (j10 - this.f33485g);
        int i11 = this.f33488j;
        if (i10 <= i11) {
            this.f33486h = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f33486h = i12;
        this.f33483e = j10 - i12;
    }

    public final void K(int i10) {
        if (i10 >= 0) {
            long j10 = this.f33483e;
            long j11 = this.f33484f;
            if (i10 <= ((int) (j10 - j11))) {
                this.f33484f = j11 + i10;
                return;
            }
        }
        if (i10 >= 0) {
            throw W.g();
        }
        throw W.e();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final void a(int i10) {
        if (this.f33487i != i10) {
            throw new W("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int d() {
        return (int) (this.f33484f - this.f33485g);
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final boolean e() {
        return this.f33484f == this.f33483e;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final void h(int i10) {
        this.f33488j = i10;
        J();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int i(int i10) {
        if (i10 < 0) {
            throw W.e();
        }
        int d7 = d() + i10;
        int i11 = this.f33488j;
        if (d7 > i11) {
            throw W.g();
        }
        this.f33488j = d7;
        J();
        return i11;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final boolean j() {
        return H() != 0;
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final C2659i k() {
        int G5 = G();
        if (G5 > 0) {
            long j10 = this.f33483e;
            long j11 = this.f33484f;
            if (G5 <= ((int) (j10 - j11))) {
                byte[] bArr = new byte[G5];
                long j12 = G5;
                N0.f33398c.c(j11, j12, bArr);
                this.f33484f += j12;
                C2659i c2659i = AbstractC2663k.f33463b;
                return new C2659i(bArr);
            }
        }
        if (G5 == 0) {
            return AbstractC2663k.f33463b;
        }
        if (G5 < 0) {
            throw W.e();
        }
        throw W.g();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final double l() {
        return Double.longBitsToDouble(F());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int m() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int n() {
        return E();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long o() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final float p() {
        return Float.intBitsToFloat(E());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int q() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long r() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int t() {
        return E();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long u() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int v() {
        return AbstractC2671o.b(G());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final long w() {
        return AbstractC2671o.c(H());
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final String x() {
        int G5 = G();
        if (G5 > 0) {
            long j10 = this.f33483e;
            long j11 = this.f33484f;
            if (G5 <= ((int) (j10 - j11))) {
                byte[] bArr = new byte[G5];
                long j12 = G5;
                N0.f33398c.c(j11, j12, bArr);
                String str = new String(bArr, V.f33406a);
                this.f33484f += j12;
                return str;
            }
        }
        if (G5 == 0) {
            return "";
        }
        if (G5 < 0) {
            throw W.e();
        }
        throw W.g();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final String y() {
        int G5 = G();
        if (G5 > 0) {
            long j10 = this.f33483e;
            long j11 = this.f33484f;
            if (G5 <= ((int) (j10 - j11))) {
                int i10 = (int) (j11 - this.f33482d);
                B0 b0 = Q0.f33405a;
                b0.getClass();
                ByteBuffer byteBuffer = this.f33481c;
                String I10 = byteBuffer.hasArray() ? b0.I(byteBuffer.arrayOffset() + i10, G5, byteBuffer.array()) : byteBuffer.isDirect() ? b0.K(i10, byteBuffer, G5) : B0.J(i10, byteBuffer, G5);
                this.f33484f += G5;
                return I10;
            }
        }
        if (G5 == 0) {
            return "";
        }
        if (G5 <= 0) {
            throw W.e();
        }
        throw W.g();
    }

    @Override // com.google.protobuf.AbstractC2671o
    public final int z() {
        if (e()) {
            this.f33487i = 0;
            return 0;
        }
        int G5 = G();
        this.f33487i = G5;
        if ((G5 >>> 3) != 0) {
            return G5;
        }
        throw W.a();
    }
}
