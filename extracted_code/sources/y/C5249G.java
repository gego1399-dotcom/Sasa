package y;

import java.util.Arrays;
import java.util.Collection;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import nk.C4449i;
import z.AbstractC5362a;

/* renamed from: y.G, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5249G {

    /* renamed from: a, reason: collision with root package name */
    public long[] f57854a = S.f57898a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f57855b = AbstractC5362a.f58653c;

    /* renamed from: c, reason: collision with root package name */
    public long[] f57856c = AbstractC5277u.f57950b;

    /* renamed from: d, reason: collision with root package name */
    public int f57857d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public int f57858e = Integer.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public int f57859f;

    /* renamed from: g, reason: collision with root package name */
    public int f57860g;

    /* renamed from: h, reason: collision with root package name */
    public int f57861h;

    public C5249G(int i10) {
        if (i10 >= 0) {
            f(S.d(i10));
        } else {
            pj.c.f("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(Object obj) {
        int i10 = this.f57860g;
        int d7 = d(obj);
        this.f57855b[d7] = obj;
        long[] jArr = this.f57856c;
        int i11 = this.f57857d;
        jArr[d7] = (i11 & 2147483647L) | 4611686016279904256L;
        if (i11 != Integer.MAX_VALUE) {
            jArr[i11] = ((d7 & 2147483647L) << 31) | (jArr[i11] & (-4611686016279904257L));
        }
        this.f57857d = d7;
        if (this.f57858e == Integer.MAX_VALUE) {
            this.f57858e = d7;
        }
        return this.f57860g != i10;
    }

    public final void b() {
        this.f57860g = 0;
        long[] jArr = this.f57854a;
        if (jArr != S.f57898a) {
            ArraysKt.F(jArr, -9187201950435737472L);
            long[] jArr2 = this.f57854a;
            int i10 = this.f57859f;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        ArraysKt.E(0, this.f57859f, null, this.f57855b);
        ArraysKt.F(this.f57856c, 4611686018427387903L);
        this.f57857d = Integer.MAX_VALUE;
        this.f57858e = Integer.MAX_VALUE;
        this.f57861h = S.a(this.f57859f) - this.f57860g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r1.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f57859f
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f57854a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L48:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L67
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f57855b
            r15 = r15[r11]
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r1)
            if (r15 == 0) goto L61
            goto L71
        L61:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L48
        L67:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L75
            r11 = -1
        L71:
            if (r11 < 0) goto L74
            return r12
        L74:
            return r2
        L75:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: y.C5249G.c(java.lang.Object):boolean");
    }

    public final int d(Object obj) {
        int i10;
        long j10;
        long j11;
        long j12;
        char c2;
        long[] jArr;
        long[] jArr2;
        long j13;
        int i11 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i12 = hashCode ^ (hashCode << 16);
        int i13 = i12 >>> 7;
        int i14 = i12 & 127;
        int i15 = this.f57859f;
        int i16 = i13 & i15;
        int i17 = 0;
        while (true) {
            long[] jArr3 = this.f57854a;
            int i18 = i16 >> 3;
            int i19 = (i16 & 7) << 3;
            long j14 = ((jArr3[i18 + 1] << (64 - i19)) & ((-i19) >> 63)) | (jArr3[i18] >>> i19);
            long j15 = i14;
            long j16 = j14 ^ (j15 * 72340172838076673L);
            long j17 = (j16 - 72340172838076673L) & (~j16) & (-9187201950435737472L);
            while (j17 != 0) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j17) >> 3) + i16) & i15;
                int i20 = i11;
                if (Intrinsics.areEqual(this.f57855b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j17 &= j17 - 1;
                i11 = i20;
            }
            int i21 = i11;
            if ((j14 & ((~j14) << 6) & (-9187201950435737472L)) != 0) {
                int e10 = e(i13);
                long j18 = 255;
                if (this.f57861h != 0 || ((this.f57854a[e10 >> 3] >> ((e10 & 7) << 3)) & 255) == 254) {
                    i10 = 0;
                    j10 = j15;
                    j11 = 255;
                    j12 = 128;
                } else {
                    int i22 = this.f57859f;
                    if (i22 > 8) {
                        c2 = 31;
                        j12 = 128;
                        if (Long.compareUnsigned(this.f57860g * 32, i22 * 25) <= 0) {
                            long[] jArr4 = this.f57854a;
                            if (jArr4 == null) {
                                i10 = 0;
                                j10 = j15;
                                j11 = 255;
                            } else {
                                int i23 = this.f57859f;
                                Object[] objArr = this.f57855b;
                                long[] jArr5 = this.f57856c;
                                long[] jArr6 = new long[i23];
                                Arrays.fill(jArr6, 0, i23, 9223372034707292159L);
                                i10 = 0;
                                int i24 = (i23 + 7) >> 3;
                                int i25 = 0;
                                while (i25 < i24) {
                                    long j19 = j18;
                                    long j20 = jArr4[i25] & (-9187201950435737472L);
                                    int i26 = i25;
                                    jArr4[i26] = ((~j20) + (j20 >>> 7)) & (-72340172838076674L);
                                    i25 = i26 + 1;
                                    j18 = j19;
                                }
                                j11 = j18;
                                int length = jArr4.length;
                                int i27 = length - 1;
                                int i28 = length - 2;
                                jArr4[i28] = (jArr4[i28] & 72057594037927935L) | (-72057594037927936L);
                                jArr4[i27] = jArr4[0];
                                int i29 = 0;
                                while (i29 != i23) {
                                    int i30 = i29 >> 3;
                                    int i31 = (i29 & 7) << 3;
                                    long j21 = (jArr4[i30] >> i31) & j11;
                                    if (j21 != 128 && j21 == 254) {
                                        Object obj2 = objArr[i29];
                                        int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i21;
                                        int i32 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                        int e11 = e(i32);
                                        int i33 = i32 & i23;
                                        if (((e11 - i33) & i23) / 8 == ((i29 - i33) & i23) / 8) {
                                            int i34 = i23;
                                            Object[] objArr2 = objArr;
                                            jArr4[i30] = (jArr4[i30] & (~(j11 << i31))) | ((r17 & 127) << i31);
                                            if (jArr6[i29] == 9223372034707292159L) {
                                                long j22 = i29;
                                                jArr6[i29] = j22 | (j22 << 32);
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i29++;
                                            i23 = i34;
                                            objArr = objArr2;
                                        } else {
                                            int i35 = i23;
                                            Object[] objArr3 = objArr;
                                            int i36 = e11 >> 3;
                                            long j23 = jArr4[i36];
                                            int i37 = (e11 & 7) << 3;
                                            if (((j23 >> i37) & j11) == 128) {
                                                jArr4[i36] = (j23 & (~(j11 << i37))) | ((r17 & 127) << i37);
                                                jArr4[i30] = (jArr4[i30] & (~(j11 << i31))) | (128 << i31);
                                                objArr3[e11] = objArr3[i29];
                                                objArr3[i29] = null;
                                                jArr5[e11] = jArr5[i29];
                                                jArr5[i29] = 4611686018427387903L;
                                                int i38 = (int) ((jArr6[i29] >> 32) & 4294967295L);
                                                int i39 = Integer.MAX_VALUE;
                                                if (i38 != Integer.MAX_VALUE) {
                                                    j13 = j15;
                                                    jArr6[i38] = e11 | (jArr6[i38] & (-4294967296L));
                                                    jArr6[i29] = (jArr6[i29] & 4294967295L) | (-4294967296L);
                                                    i39 = Integer.MAX_VALUE;
                                                } else {
                                                    j13 = j15;
                                                    jArr6[i29] = (Integer.MAX_VALUE << 32) | e11;
                                                }
                                                jArr6[e11] = (i29 << 32) | i39;
                                            } else {
                                                j13 = j15;
                                                jArr4[i36] = ((r17 & 127) << i37) | (j23 & (~(j11 << i37)));
                                                Object obj3 = objArr3[e11];
                                                objArr3[e11] = objArr3[i29];
                                                objArr3[i29] = obj3;
                                                long j24 = jArr5[e11];
                                                jArr5[e11] = jArr5[i29];
                                                jArr5[i29] = j24;
                                                int i40 = (int) ((jArr6[i29] >> 32) & 4294967295L);
                                                if (i40 != Integer.MAX_VALUE) {
                                                    long j25 = e11;
                                                    jArr6[i40] = (jArr6[i40] & (-4294967296L)) | j25;
                                                    jArr6[i29] = (jArr6[i29] & 4294967295L) | (j25 << 32);
                                                } else {
                                                    long j26 = e11;
                                                    jArr6[i29] = j26 | (j26 << 32);
                                                    i40 = i29;
                                                }
                                                jArr6[e11] = (i40 << 32) | i29;
                                                i29--;
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i29++;
                                            i23 = i35;
                                            objArr = objArr3;
                                            j15 = j13;
                                        }
                                    } else {
                                        i29++;
                                    }
                                }
                                j10 = j15;
                                this.f57861h = S.a(this.f57859f) - this.f57860g;
                                long[] jArr7 = this.f57856c;
                                int length2 = jArr7.length;
                                for (int i41 = 0; i41 < length2; i41++) {
                                    long j27 = jArr7[i41];
                                    jArr7[i41] = (((j27 & (-4611686018427387904L)) | (((int) ((j27 >> 31) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr6[r4] & 4294967295L))) << 31) | (((int) (j27 & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr6[r6] & 4294967295L));
                                }
                                int i42 = this.f57857d;
                                if (i42 != Integer.MAX_VALUE) {
                                    this.f57857d = (int) (jArr6[i42] & 4294967295L);
                                }
                                int i43 = this.f57858e;
                                if (i43 != Integer.MAX_VALUE) {
                                    this.f57858e = (int) (jArr6[i43] & 4294967295L);
                                }
                            }
                            e10 = e(i13);
                        }
                    } else {
                        c2 = 31;
                        j12 = 128;
                    }
                    i10 = 0;
                    j10 = j15;
                    j11 = 255;
                    int b7 = S.b(this.f57859f);
                    long[] jArr8 = this.f57854a;
                    Object[] objArr4 = this.f57855b;
                    long[] jArr9 = this.f57856c;
                    int i44 = this.f57859f;
                    int[] iArr = new int[i44];
                    f(b7);
                    long[] jArr10 = this.f57854a;
                    Object[] objArr5 = this.f57855b;
                    long[] jArr11 = this.f57856c;
                    int i45 = this.f57859f;
                    int i46 = 0;
                    while (i46 < i44) {
                        if (((jArr8[i46 >> 3] >> ((i46 & 7) << 3)) & 255) < j12) {
                            Object obj4 = objArr4[i46];
                            int hashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i21;
                            int i47 = hashCode3 ^ (hashCode3 << 16);
                            int e12 = e(i47 >>> 7);
                            jArr = jArr10;
                            jArr2 = jArr8;
                            long j28 = i47 & 127;
                            int i48 = e12 >> 3;
                            int i49 = (e12 & 7) << 3;
                            long j29 = (jArr[i48] & (~(255 << i49))) | (j28 << i49);
                            jArr[i48] = j29;
                            jArr[(((e12 - 7) & i45) + (i45 & 7)) >> 3] = j29;
                            objArr5[e12] = obj4;
                            jArr11[e12] = jArr9[i46];
                            iArr[i46] = e12;
                        } else {
                            jArr = jArr10;
                            jArr2 = jArr8;
                        }
                        i46++;
                        jArr8 = jArr2;
                        jArr10 = jArr;
                    }
                    long[] jArr12 = this.f57856c;
                    int length3 = jArr12.length;
                    for (int i50 = 0; i50 < length3; i50++) {
                        long j30 = jArr12[i50];
                        jArr12[i50] = (((j30 & (-4611686018427387904L)) | (((int) ((j30 >> c2) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[r4])) << c2) | (((int) (j30 & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[r6]);
                    }
                    int i51 = this.f57857d;
                    if (i51 != Integer.MAX_VALUE) {
                        this.f57857d = iArr[i51];
                    }
                    int i52 = this.f57858e;
                    if (i52 != Integer.MAX_VALUE) {
                        this.f57858e = iArr[i52];
                    }
                    e10 = e(i13);
                }
                this.f57860g++;
                int i53 = this.f57861h;
                long[] jArr13 = this.f57854a;
                int i54 = e10 >> 3;
                long j31 = jArr13[i54];
                int i55 = (e10 & 7) << 3;
                if (((j31 >> i55) & j11) == j12) {
                    i10 = 1;
                }
                this.f57861h = i53 - i10;
                int i56 = this.f57859f;
                long j32 = (j31 & (~(j11 << i55))) | (j10 << i55);
                jArr13[i54] = j32;
                jArr13[(((e10 - 7) & i56) + (i56 & 7)) >> 3] = j32;
                return e10;
            }
            i17 += 8;
            i16 = (i16 + i17) & i15;
            i11 = i21;
        }
    }

    public final int e(int i10) {
        int i11 = this.f57859f;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f57854a;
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

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5249G)) {
            return false;
        }
        C5249G c5249g = (C5249G) obj;
        if (c5249g.f57860g != this.f57860g) {
            return false;
        }
        Object[] objArr = this.f57855b;
        long[] jArr = this.f57854a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && !c5249g.c(objArr[(i10 << 3) + i12])) {
                            return false;
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return true;
    }

    public final void f(int i10) {
        long[] jArr;
        long[] jArr2;
        int max = i10 > 0 ? Math.max(7, S.c(i10)) : 0;
        this.f57859f = max;
        if (max == 0) {
            jArr = S.f57898a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            ArraysKt.F(jArr, -9187201950435737472L);
        }
        this.f57854a = jArr;
        int i11 = max >> 3;
        long j10 = 255 << ((max & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f57861h = S.a(this.f57859f) - this.f57860g;
        this.f57855b = max == 0 ? AbstractC5362a.f58653c : new Object[max];
        if (max == 0) {
            jArr2 = AbstractC5277u.f57950b;
        } else {
            jArr2 = new long[max];
            ArraysKt.F(jArr2, 4611686018427387903L);
        }
        this.f57856c = jArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r1.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f57859f
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f57854a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L48:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L67
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f57855b
            r15 = r15[r11]
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r1)
            if (r15 == 0) goto L61
            goto L71
        L61:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L48
        L67:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L7a
            r11 = -1
        L71:
            if (r11 < 0) goto L74
            r2 = r12
        L74:
            if (r2 == 0) goto L79
            r0.h(r11)
        L79:
            return r2
        L7a:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: y.C5249G.g(java.lang.Object):boolean");
    }

    public final void h(int i10) {
        this.f57860g--;
        long[] jArr = this.f57854a;
        int i11 = this.f57859f;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f57855b[i10] = null;
        long[] jArr2 = this.f57856c;
        long j11 = jArr2[i10];
        int i14 = (int) ((j11 >> 31) & 2147483647L);
        int i15 = (int) (j11 & 2147483647L);
        if (i14 != Integer.MAX_VALUE) {
            jArr2[i14] = (jArr2[i14] & (-2147483648L)) | (i15 & 2147483647L);
        } else {
            this.f57857d = i15;
        }
        if (i15 != Integer.MAX_VALUE) {
            jArr2[i15] = ((i14 & 2147483647L) << 31) | (jArr2[i15] & (-4611686016279904257L));
        } else {
            this.f57858e = i14;
        }
        jArr2[i10] = 4611686018427387903L;
    }

    public final int hashCode() {
        int i10 = (this.f57859f * 31) + this.f57860g;
        Object[] objArr = this.f57855b;
        long[] jArr = this.f57854a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i11 << 3) + i13];
                            if (!Intrinsics.areEqual(obj, this)) {
                                i10 += obj != null ? obj.hashCode() : 0;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        return i10;
                    }
                }
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        return i10;
    }

    public final boolean i(Collection elements) {
        Intrinsics.d(elements, "elements");
        Object[] objArr = this.f57855b;
        int i10 = this.f57860g;
        long[] jArr = this.f57854a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i11 << 3) + i13;
                            if (!CollectionsKt.D(elements, objArr[i14])) {
                                h(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                }
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        return i10 != this.f57860g;
    }

    public final String toString() {
        C4449i c4449i = new C4449i(12, this);
        StringBuilder sb2 = new StringBuilder("[");
        Object[] objArr = this.f57855b;
        long[] jArr = this.f57856c;
        int i10 = this.f57858e;
        int i11 = 0;
        while (true) {
            if (i10 == Integer.MAX_VALUE) {
                sb2.append((CharSequence) "]");
                break;
            }
            int i12 = (int) ((jArr[i10] >> 31) & 2147483647L);
            Object obj = objArr[i10];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append((CharSequence) c4449i.invoke(obj));
            i11++;
            i10 = i12;
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }
}
