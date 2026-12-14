package y;

import kotlin.collections.ArraysKt;
import z.AbstractC5362a;

/* loaded from: classes3.dex */
public final class z extends AbstractC5271n {

    /* renamed from: f, reason: collision with root package name */
    public int f57968f;

    public z(int i10) {
        this.f57934a = S.f57898a;
        this.f57935b = AbstractC5273p.f57940a;
        this.f57936c = AbstractC5362a.f58653c;
        if (i10 >= 0) {
            f(S.d(i10));
        } else {
            pj.c.f("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void c() {
        this.f57938e = 0;
        long[] jArr = this.f57934a;
        if (jArr != S.f57898a) {
            ArraysKt.F(jArr, -9187201950435737472L);
            long[] jArr2 = this.f57934a;
            int i10 = this.f57937d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        ArraysKt.E(0, this.f57937d, null, this.f57936c);
        this.f57968f = S.a(this.f57937d) - this.f57938e;
    }

    public final int d(int i10) {
        long j10;
        long j11;
        int i11;
        long j12;
        long[] jArr;
        long[] jArr2;
        int[] iArr;
        Object[] objArr;
        int i12;
        int i13 = -862048943;
        int hashCode = Integer.hashCode(i10) * (-862048943);
        int i14 = hashCode ^ (hashCode << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = this.f57937d;
        int i18 = i15 & i17;
        int i19 = 0;
        while (true) {
            long[] jArr3 = this.f57934a;
            int i20 = i18 >> 3;
            int i21 = (i18 & 7) << 3;
            int i22 = 1;
            long j13 = ((jArr3[i20 + 1] << (64 - i21)) & ((-i21) >> 63)) | (jArr3[i20] >>> i21);
            long j14 = i16;
            int i23 = i19;
            int i24 = 0;
            long j15 = j13 ^ (j14 * 72340172838076673L);
            long j16 = (~j15) & (j15 - 72340172838076673L) & (-9187201950435737472L);
            while (j16 != 0) {
                int numberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j16) >> 3)) & i17;
                int i25 = i13;
                int i26 = i24;
                if (this.f57935b[numberOfTrailingZeros] == i10) {
                    return numberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i13 = i25;
                i24 = i26;
            }
            int i27 = i13;
            int i28 = i24;
            if ((((~j13) << 6) & j13 & (-9187201950435737472L)) != 0) {
                int e10 = e(i15);
                long j17 = 255;
                if (this.f57968f != 0 || ((this.f57934a[e10 >> 3] >> ((e10 & 7) << 3)) & 255) == 254) {
                    j10 = 255;
                    j11 = j14;
                    i11 = 1;
                    j12 = 128;
                } else {
                    int i29 = this.f57937d;
                    if (i29 > 8) {
                        j12 = 128;
                        if (Long.compareUnsigned(this.f57938e * 32, i29 * 25) <= 0) {
                            long[] jArr4 = this.f57934a;
                            int i30 = this.f57937d;
                            int[] iArr2 = this.f57935b;
                            Object[] objArr2 = this.f57936c;
                            int i31 = (i30 + 7) >> 3;
                            int i32 = i28;
                            while (i32 < i31) {
                                long j18 = j17;
                                long j19 = jArr4[i32] & (-9187201950435737472L);
                                jArr4[i32] = (-72340172838076674L) & ((~j19) + (j19 >>> 7));
                                i32++;
                                j14 = j14;
                                j17 = j18;
                            }
                            j10 = j17;
                            j11 = j14;
                            int L10 = ArraysKt.L(jArr4);
                            int i33 = L10 - 1;
                            long j20 = 72057594037927935L;
                            jArr4[i33] = (jArr4[i33] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[L10] = jArr4[i28];
                            int i34 = i28;
                            while (i34 != i30) {
                                int i35 = i34 >> 3;
                                int i36 = (i34 & 7) << 3;
                                long j21 = (jArr4[i35] >> i36) & j10;
                                if (j21 != 128 && j21 == 254) {
                                    int hashCode2 = Integer.hashCode(iArr2[i34]) * i27;
                                    int i37 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int e11 = e(i37);
                                    int i38 = i37 & i30;
                                    if (((e11 - i38) & i30) / 8 == ((i34 - i38) & i30) / 8) {
                                        long j22 = j20;
                                        jArr4[i35] = ((r8 & 127) << i36) | ((~(j10 << i36)) & jArr4[i35]);
                                        jArr4[jArr4.length - i22] = (jArr4[i28] & j22) | Long.MIN_VALUE;
                                        i34++;
                                        j20 = j22;
                                    } else {
                                        long j23 = j20;
                                        int i39 = e11 >> 3;
                                        long j24 = jArr4[i39];
                                        int i40 = (e11 & 7) << 3;
                                        if (((j24 >> i40) & j10) == 128) {
                                            i12 = i22;
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            jArr4[i39] = ((~(j10 << i40)) & j24) | ((r8 & 127) << i40);
                                            jArr4[i35] = (jArr4[i35] & (~(j10 << i36))) | (128 << i36);
                                            iArr[e11] = iArr[i34];
                                            iArr[i34] = i28;
                                            objArr[e11] = objArr[i34];
                                            objArr[i34] = null;
                                        } else {
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            i12 = i22;
                                            jArr4[i39] = ((r8 & 127) << i40) | ((~(j10 << i40)) & j24);
                                            int i41 = iArr[e11];
                                            iArr[e11] = iArr[i34];
                                            iArr[i34] = i41;
                                            Object obj = objArr[e11];
                                            objArr[e11] = objArr[i34];
                                            objArr[i34] = obj;
                                            i34--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[i28] & j23) | Long.MIN_VALUE;
                                        i34++;
                                        j20 = j23;
                                        i22 = i12;
                                        iArr2 = iArr;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i34++;
                                }
                            }
                            i11 = i22;
                            this.f57968f = S.a(this.f57937d) - this.f57938e;
                            e10 = e(i15);
                        }
                    } else {
                        j12 = 128;
                    }
                    j10 = 255;
                    j11 = j14;
                    i11 = 1;
                    int b7 = S.b(this.f57937d);
                    long[] jArr5 = this.f57934a;
                    int[] iArr3 = this.f57935b;
                    Object[] objArr3 = this.f57936c;
                    int i42 = this.f57937d;
                    f(b7);
                    long[] jArr6 = this.f57934a;
                    int[] iArr4 = this.f57935b;
                    Object[] objArr4 = this.f57936c;
                    int i43 = this.f57937d;
                    int i44 = i28;
                    while (i44 < i42) {
                        if (((jArr5[i44 >> 3] >> ((i44 & 7) << 3)) & 255) < j12) {
                            int i45 = iArr3[i44];
                            int hashCode3 = Integer.hashCode(i45) * i27;
                            int i46 = hashCode3 ^ (hashCode3 << 16);
                            int e12 = e(i46 >>> 7);
                            long j25 = i46 & 127;
                            int i47 = e12 >> 3;
                            int i48 = (e12 & 7) << 3;
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j26 = (jArr6[i47] & (~(255 << i48))) | (j25 << i48);
                            jArr[i47] = j26;
                            jArr[(((e12 - 7) & i43) + (i43 & 7)) >> 3] = j26;
                            iArr4[e12] = i45;
                            objArr4[e12] = objArr3[i44];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i44++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    e10 = e(i15);
                }
                this.f57938e++;
                int i49 = this.f57968f;
                long[] jArr7 = this.f57934a;
                int i50 = e10 >> 3;
                long j27 = jArr7[i50];
                int i51 = (e10 & 7) << 3;
                if (((j27 >> i51) & j10) != j12) {
                    i11 = i28;
                }
                this.f57968f = i49 - i11;
                int i52 = this.f57937d;
                long j28 = (j27 & (~(j10 << i51))) | (j11 << i51);
                jArr7[i50] = j28;
                jArr7[(((e10 - 7) & i52) + (i52 & 7)) >> 3] = j28;
                return e10;
            }
            i19 = i23 + 8;
            i18 = (i18 + i19) & i17;
            i13 = i27;
        }
    }

    public final int e(int i10) {
        int i11 = this.f57937d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f57934a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = j10 & ((~j10) << 7) & (-9187201950435737472L);
            if (j11 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    public final void f(int i10) {
        long[] jArr;
        int max = i10 > 0 ? Math.max(7, S.c(i10)) : 0;
        this.f57937d = max;
        if (max == 0) {
            jArr = S.f57898a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            ArraysKt.F(jArr, -9187201950435737472L);
        }
        this.f57934a = jArr;
        int i11 = max >> 3;
        long j10 = 255 << ((max & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f57968f = S.a(this.f57937d) - this.f57938e;
        this.f57935b = new int[max];
        this.f57936c = new Object[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(int r14) {
        /*
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f57937d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f57934a
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r9 = r4[r5]
            int r4 = 64 - r6
            long r4 = r9 << r4
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3f:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L5a
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.f57935b
            r11 = r11[r10]
            if (r11 != r14) goto L54
            goto L64
        L54:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3f
        L5a:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L97
            r10 = -1
        L64:
            r14 = 0
            if (r10 < 0) goto L96
            int r0 = r13.f57938e
            int r0 = r0 + (-1)
            r13.f57938e = r0
            long[] r0 = r13.f57934a
            int r1 = r13.f57937d
            int r2 = r10 >> 3
            r3 = r10 & 7
            int r3 = r3 << 3
            r4 = r0[r2]
            r6 = 255(0xff, double:1.26E-321)
            long r6 = r6 << r3
            long r6 = ~r6
            long r4 = r4 & r6
            r6 = 254(0xfe, double:1.255E-321)
            long r6 = r6 << r3
            long r3 = r4 | r6
            r0[r2] = r3
            int r2 = r10 + (-7)
            r2 = r2 & r1
            r1 = r1 & 7
            int r2 = r2 + r1
            int r1 = r2 >> 3
            r0[r1] = r3
            java.lang.Object[] r0 = r13.f57936c
            r1 = r0[r10]
            r0[r10] = r14
            return r1
        L96:
            return r14
        L97:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: y.z.g(int):java.lang.Object");
    }

    public final void h(int i10, Object obj) {
        int d7 = d(i10);
        this.f57935b[d7] = i10;
        this.f57936c[d7] = obj;
    }

    public /* synthetic */ z() {
        this(6);
    }
}
