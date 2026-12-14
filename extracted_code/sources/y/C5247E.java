package y;

import com.huawei.hms.framework.common.ContainerUtils;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC5362a;

/* renamed from: y.E, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5247E {

    /* renamed from: a, reason: collision with root package name */
    public long[] f57847a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f57848b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f57849c;

    /* renamed from: d, reason: collision with root package name */
    public int f57850d;

    /* renamed from: e, reason: collision with root package name */
    public int f57851e;

    /* renamed from: f, reason: collision with root package name */
    public int f57852f;

    public C5247E(int i10) {
        this.f57847a = S.f57898a;
        this.f57848b = AbstractC5362a.f58653c;
        this.f57849c = AbstractC5273p.f57940a;
        if (i10 >= 0) {
            f(S.d(i10));
        } else {
            pj.c.f("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.f57851e = 0;
        long[] jArr = this.f57847a;
        if (jArr != S.f57898a) {
            ArraysKt.F(jArr, -9187201950435737472L);
            long[] jArr2 = this.f57847a;
            int i10 = this.f57850d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        ArraysKt.E(0, this.f57850d, null, this.f57848b);
        this.f57852f = S.a(this.f57850d) - this.f57851e;
    }

    public final int b(int i10) {
        int i11 = this.f57850d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f57847a;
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

    public final int c(Object obj) {
        long j10;
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        int i10;
        Object[] objArr;
        int i11 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i12 = hashCode ^ (hashCode << 16);
        int i13 = i12 >>> 7;
        int i14 = i12 & 127;
        int i15 = this.f57850d;
        int i16 = i13 & i15;
        int i17 = 0;
        while (true) {
            long[] jArr3 = this.f57847a;
            int i18 = i16 >> 3;
            int i19 = (i16 & 7) << 3;
            long j13 = ((jArr3[i18 + 1] << (64 - i19)) & ((-i19) >> 63)) | (jArr3[i18] >>> i19);
            long j14 = i14;
            int i20 = i14;
            long j15 = j13 ^ (j14 * 72340172838076673L);
            long j16 = (~j15) & (j15 - 72340172838076673L) & (-9187201950435737472L);
            while (j16 != 0) {
                int numberOfTrailingZeros = (i16 + (Long.numberOfTrailingZeros(j16) >> 3)) & i15;
                int i21 = i11;
                if (Intrinsics.areEqual(this.f57848b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i11 = i21;
            }
            int i22 = i11;
            if ((((~j13) << 6) & j13 & (-9187201950435737472L)) != 0) {
                int b7 = b(i13);
                long j17 = 255;
                if (this.f57852f != 0 || ((this.f57847a[b7 >> 3] >> ((b7 & 7) << 3)) & 255) == 254) {
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                } else {
                    int i23 = this.f57850d;
                    if (i23 > 8) {
                        int i24 = 8;
                        if (Long.compareUnsigned(this.f57851e * 32, i23 * 25) <= 0) {
                            long[] jArr4 = this.f57847a;
                            int i25 = this.f57850d;
                            Object[] objArr2 = this.f57848b;
                            int[] iArr = this.f57849c;
                            j12 = 128;
                            int i26 = (i25 + 7) >> 3;
                            int i27 = 0;
                            while (i27 < i26) {
                                long j18 = j17;
                                long j19 = jArr4[i27] & (-9187201950435737472L);
                                jArr4[i27] = (-72340172838076674L) & ((~j19) + (j19 >>> 7));
                                i27++;
                                i24 = i24;
                                j14 = j14;
                                j17 = j18;
                            }
                            j10 = j17;
                            j11 = j14;
                            int i28 = i24;
                            int L10 = ArraysKt.L(jArr4);
                            int i29 = L10 - 1;
                            long j20 = 72057594037927935L;
                            jArr4[i29] = (jArr4[i29] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[L10] = jArr4[0];
                            int i30 = 0;
                            while (i30 != i25) {
                                int i31 = i30 >> 3;
                                int i32 = (i30 & 7) << 3;
                                long j21 = (jArr4[i31] >> i32) & j10;
                                if (j21 != 128 && j21 == 254) {
                                    Object obj2 = objArr2[i30];
                                    int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i22;
                                    int i33 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int b8 = b(i33);
                                    int i34 = i33 & i25;
                                    long j22 = j20;
                                    if (((b8 - i34) & i25) / 8 == ((i30 - i34) & i25) / i28) {
                                        jArr4[i31] = ((r8 & 127) << i32) | (jArr4[i31] & (~(j10 << i32)));
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j22) | Long.MIN_VALUE;
                                        i30++;
                                        i28 = i28;
                                        j20 = j22;
                                    } else {
                                        int i35 = i28;
                                        int i36 = b8 >> 3;
                                        long j23 = jArr4[i36];
                                        int i37 = (b8 & 7) << 3;
                                        if (((j23 >> i37) & j10) == 128) {
                                            i10 = i25;
                                            objArr = objArr2;
                                            jArr4[i36] = ((~(j10 << i37)) & j23) | ((r8 & 127) << i37);
                                            jArr4[i31] = (jArr4[i31] & (~(j10 << i32))) | (128 << i32);
                                            objArr[b8] = objArr[i30];
                                            objArr[i30] = null;
                                            iArr[b8] = iArr[i30];
                                            iArr[i30] = 0;
                                        } else {
                                            i10 = i25;
                                            objArr = objArr2;
                                            jArr4[i36] = ((r8 & 127) << i37) | ((~(j10 << i37)) & j23);
                                            Object obj3 = objArr[b8];
                                            objArr[b8] = objArr[i30];
                                            objArr[i30] = obj3;
                                            int i38 = iArr[b8];
                                            iArr[b8] = iArr[i30];
                                            iArr[i30] = i38;
                                            i30--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j22) | Long.MIN_VALUE;
                                        i30++;
                                        i25 = i10;
                                        i28 = i35;
                                        j20 = j22;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i30++;
                                }
                            }
                            this.f57852f = S.a(this.f57850d) - this.f57851e;
                            b7 = b(i13);
                        }
                    }
                    j10 = 255;
                    j11 = j14;
                    j12 = 128;
                    int b10 = S.b(this.f57850d);
                    long[] jArr5 = this.f57847a;
                    Object[] objArr3 = this.f57848b;
                    int[] iArr2 = this.f57849c;
                    int i39 = this.f57850d;
                    f(b10);
                    long[] jArr6 = this.f57847a;
                    Object[] objArr4 = this.f57848b;
                    int[] iArr3 = this.f57849c;
                    int i40 = this.f57850d;
                    int i41 = 0;
                    while (i41 < i39) {
                        if (((jArr5[i41 >> 3] >> ((i41 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i41];
                            int hashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i22;
                            int i42 = hashCode3 ^ (hashCode3 << 16);
                            int b11 = b(i42 >>> 7);
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j24 = i42 & 127;
                            int i43 = b11 >> 3;
                            int i44 = (b11 & 7) << 3;
                            long j25 = (jArr[i43] & (~(255 << i44))) | (j24 << i44);
                            jArr[i43] = j25;
                            jArr[(((b11 - 7) & i40) + (i40 & 7)) >> 3] = j25;
                            objArr4[b11] = obj4;
                            iArr3[b11] = iArr2[i41];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i41++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    b7 = b(i13);
                }
                this.f57851e++;
                int i45 = this.f57852f;
                long[] jArr7 = this.f57847a;
                int i46 = b7 >> 3;
                long j26 = jArr7[i46];
                int i47 = (b7 & 7) << 3;
                this.f57852f = i45 - (((j26 >> i47) & j10) == j12 ? 1 : 0);
                int i48 = this.f57850d;
                long j27 = (j26 & (~(j10 << i47))) | (j11 << i47);
                jArr7[i46] = j27;
                jArr7[(((b7 - 7) & i48) + (i48 & 7)) >> 3] = j27;
                return ~b7;
            }
            i17 += 8;
            i16 = (i16 + i17) & i15;
            i14 = i20;
            i11 = i22;
        }
    }

    public final int d(Object obj) {
        int i10 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = hashCode ^ (hashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f57850d;
        int i14 = i11 >>> 7;
        while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.f57847a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (i12 * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (Intrinsics.areEqual(this.f57848b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i10 += 8;
            i14 = i15 + i10;
        }
    }

    public final int e(Object obj) {
        int d7 = d(obj);
        if (d7 >= 0) {
            return this.f57849c[d7];
        }
        pj.c.i("There is no key " + obj + " in the map");
        throw null;
    }

    public final boolean equals(Object obj) {
        boolean z5;
        boolean z6;
        boolean z10 = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5247E)) {
            return false;
        }
        C5247E c5247e = (C5247E) obj;
        if (c5247e.f57851e != this.f57851e) {
            return false;
        }
        Object[] objArr = this.f57848b;
        int[] iArr = this.f57849c;
        long[] jArr = this.f57847a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        loop0: while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                int i12 = 0;
                while (i12 < i11) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj2 = objArr[i13];
                        int i14 = iArr[i13];
                        int d7 = c5247e.d(obj2);
                        if (d7 < 0) {
                            break loop0;
                        }
                        z6 = z10;
                        if (i14 != c5247e.f57849c[d7]) {
                            break loop0;
                        }
                    } else {
                        z6 = z10;
                    }
                    j10 >>= 8;
                    i12++;
                    z10 = z6;
                }
                z5 = z10;
                if (i11 != 8) {
                    return z5;
                }
            } else {
                z5 = z10;
            }
            if (i10 == length) {
                return z5;
            }
            i10++;
            z10 = z5;
        }
        return false;
    }

    public final void f(int i10) {
        long[] jArr;
        int max = i10 > 0 ? Math.max(7, S.c(i10)) : 0;
        this.f57850d = max;
        if (max == 0) {
            jArr = S.f57898a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            ArraysKt.F(jArr, -9187201950435737472L);
        }
        this.f57847a = jArr;
        int i11 = max >> 3;
        long j10 = 255 << ((max & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        this.f57852f = S.a(this.f57850d) - this.f57851e;
        this.f57848b = new Object[max];
        this.f57849c = new int[max];
    }

    public final void g(int i10) {
        this.f57851e--;
        long[] jArr = this.f57847a;
        int i11 = this.f57850d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f57848b[i10] = null;
    }

    public final void h(int i10, Object obj) {
        int c2 = c(obj);
        if (c2 < 0) {
            c2 = ~c2;
        }
        this.f57848b[c2] = obj;
        this.f57849c[c2] = i10;
    }

    public final int hashCode() {
        Object[] objArr = this.f57848b;
        int[] iArr = this.f57849c;
        long[] jArr = this.f57847a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j10) < 128) {
                        int i14 = (i10 << 3) + i13;
                        Object obj = objArr[i14];
                        i11 += Integer.hashCode(iArr[i14]) ^ (obj != null ? obj.hashCode() : 0);
                    }
                    j10 >>= 8;
                }
                if (i12 != 8) {
                    return i11;
                }
            }
            if (i10 == length) {
                return i11;
            }
            i10++;
        }
    }

    public final String toString() {
        if (this.f57851e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        Object[] objArr = this.f57848b;
        int[] iArr = this.f57849c;
        long[] jArr = this.f57847a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i10 << 3) + i13;
                            Object obj = objArr[i14];
                            int i15 = iArr[i14];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
                            sb2.append(i15);
                            i11++;
                            if (i11 < this.f57851e) {
                                sb2.append(", ");
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }

    public /* synthetic */ C5247E() {
        this(6);
    }
}
