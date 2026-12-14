package r0;

import androidx.room.I;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import y.C5244B;

/* loaded from: classes3.dex */
public final class l implements Iterable, Lj.a {

    /* renamed from: e, reason: collision with root package name */
    public static final l f54453e = new l(0, 0, 0, null);

    /* renamed from: a, reason: collision with root package name */
    public final long f54454a;

    /* renamed from: b, reason: collision with root package name */
    public final long f54455b;

    /* renamed from: c, reason: collision with root package name */
    public final long f54456c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f54457d;

    public l(long j10, long j11, long j12, long[] jArr) {
        this.f54454a = j10;
        this.f54455b = j11;
        this.f54456c = j12;
        this.f54457d = jArr;
    }

    public final l f(l lVar) {
        l lVar2;
        long j10;
        long[] jArr;
        l lVar3 = f54453e;
        if (lVar == lVar3) {
            return this;
        }
        if (this == lVar3) {
            return lVar3;
        }
        long j11 = lVar.f54456c;
        long j12 = lVar.f54456c;
        long[] jArr2 = lVar.f54457d;
        long j13 = lVar.f54455b;
        long j14 = lVar.f54454a;
        long j15 = this.f54456c;
        if (j11 == j15 && jArr2 == (jArr = this.f54457d)) {
            return new l(this.f54454a & (~j14), this.f54455b & (~j13), j15, jArr);
        }
        if (jArr2 != null) {
            lVar2 = this;
            for (long j16 : jArr2) {
                lVar2 = lVar2.n(j16);
            }
        } else {
            lVar2 = this;
        }
        long j17 = 0;
        if (j13 != 0) {
            int i10 = 0;
            while (i10 < 64) {
                if (((1 << i10) & j13) != j17) {
                    j10 = j17;
                    lVar2 = lVar2.n(i10 + j12);
                } else {
                    j10 = j17;
                }
                i10++;
                j17 = j10;
            }
        }
        long j18 = j17;
        if (j14 != j18) {
            for (int i11 = 0; i11 < 64; i11++) {
                if (((1 << i11) & j14) != j18) {
                    lVar2 = lVar2.n(i11 + j12 + 64);
                }
            }
        }
        return lVar2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return I.p1(new k(this, null));
    }

    public final l n(long j10) {
        long[] jArr;
        int e10;
        long[] jArr2;
        long j11 = j10 - this.f54456c;
        long j12 = 0;
        if (Intrinsics.f(j11, j12) >= 0 && Intrinsics.f(j11, 64) < 0) {
            long j13 = 1 << ((int) j11);
            long j14 = this.f54455b;
            if ((j14 & j13) != 0) {
                return new l(this.f54454a, j14 & (~j13), this.f54456c, this.f54457d);
            }
        } else if (Intrinsics.f(j11, 64) >= 0 && Intrinsics.f(j11, 128) < 0) {
            long j15 = 1 << (((int) j11) - 64);
            long j16 = this.f54454a;
            if ((j16 & j15) != 0) {
                return new l(j16 & (~j15), this.f54455b, this.f54456c, this.f54457d);
            }
        } else if (Intrinsics.f(j11, j12) < 0 && (jArr = this.f54457d) != null && (e10 = m.e(jArr, j10)) >= 0) {
            int length = jArr.length;
            int i10 = length - 1;
            if (i10 == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i10];
                if (e10 > 0) {
                    ArraysKt.x(jArr, jArr3, 0, 0, e10);
                }
                if (e10 < i10) {
                    ArraysKt.x(jArr, jArr3, e10, e10 + 1, length);
                }
                jArr2 = jArr3;
            }
            return new l(this.f54454a, this.f54455b, this.f54456c, jArr2);
        }
        return this;
    }

    public final boolean r(long j10) {
        long[] jArr;
        long j11 = j10 - this.f54456c;
        long j12 = 0;
        return (Intrinsics.f(j11, j12) < 0 || Intrinsics.f(j11, (long) 64) >= 0) ? (Intrinsics.f(j11, (long) 64) < 0 || Intrinsics.f(j11, (long) 128) >= 0) ? Intrinsics.f(j11, j12) <= 0 && (jArr = this.f54457d) != null && m.e(jArr, j10) >= 0 : ((1 << (((int) j11) - 64)) & this.f54454a) != 0 : ((1 << ((int) j11)) & this.f54455b) != 0;
    }

    public final l s(l lVar) {
        l lVar2;
        l lVar3;
        long[] jArr;
        l lVar4 = f54453e;
        if (lVar == lVar4) {
            return this;
        }
        if (this == lVar4) {
            return lVar;
        }
        long j10 = lVar.f54456c;
        long j11 = lVar.f54456c;
        long[] jArr2 = lVar.f54457d;
        long j12 = lVar.f54455b;
        long j13 = lVar.f54454a;
        long j14 = this.f54456c;
        long j15 = this.f54455b;
        long j16 = this.f54454a;
        if (j10 == j14 && jArr2 == (jArr = this.f54457d)) {
            return new l(j16 | j13, j15 | j12, j14, jArr);
        }
        int i10 = 0;
        long[] jArr3 = this.f54457d;
        if (jArr3 != null) {
            if (jArr2 != null) {
                lVar2 = this;
                for (long j17 : jArr2) {
                    lVar2 = lVar2.t(j17);
                }
            } else {
                lVar2 = this;
            }
            if (j12 != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if (((1 << i11) & j12) != 0) {
                        lVar2 = lVar2.t(i11 + j11);
                    }
                }
            }
            if (j13 != 0) {
                while (i10 < 64) {
                    if (((1 << i10) & j13) != 0) {
                        lVar2 = lVar2.t(i10 + j11 + 64);
                    }
                    i10++;
                }
            }
            return lVar2;
        }
        if (jArr3 != null) {
            lVar3 = lVar;
            for (long j18 : jArr3) {
                lVar3 = lVar3.t(j18);
            }
        } else {
            lVar3 = lVar;
        }
        long j19 = this.f54456c;
        if (j15 != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if (((1 << i12) & j15) != 0) {
                    lVar3 = lVar3.t(i12 + j19);
                }
            }
        }
        if (j16 != 0) {
            while (i10 < 64) {
                if (((1 << i10) & j16) != 0) {
                    lVar3 = lVar3.t(i10 + j19 + 64);
                }
                i10++;
            }
        }
        return lVar3;
    }

    public final l t(long j10) {
        long[] jArr;
        long j11;
        long[] jArr2;
        long[] jArr3;
        long[] jArr4;
        long j12 = this.f54456c;
        long j13 = j10 - j12;
        long j14 = 0;
        int f6 = Intrinsics.f(j13, j14);
        long j15 = this.f54455b;
        int i10 = 64;
        long j16 = 0;
        if (f6 < 0 || Intrinsics.f(j13, 64) >= 0) {
            long j17 = 64;
            int f10 = Intrinsics.f(j13, j17);
            long j18 = this.f54454a;
            if (f10 < 0 || Intrinsics.f(j13, 128) >= 0) {
                long j19 = 128;
                int f11 = Intrinsics.f(j13, j19);
                long[] jArr5 = this.f54457d;
                if (f11 < 0) {
                    if (jArr5 == null) {
                        return new l(this.f54454a, this.f54455b, this.f54456c, new long[]{j10});
                    }
                    int e10 = m.e(jArr5, j10);
                    if (e10 < 0) {
                        int i11 = -(e10 + 1);
                        int length = jArr5.length;
                        long[] jArr6 = new long[length + 1];
                        ArraysKt.x(jArr5, jArr6, 0, 0, i11);
                        ArraysKt.x(jArr5, jArr6, i11 + 1, i11, length);
                        jArr6[i11] = j10;
                        return new l(this.f54454a, this.f54455b, this.f54456c, jArr6);
                    }
                } else if (!r(j10)) {
                    long j20 = 1;
                    long j21 = ((j10 + j20) / j17) * j17;
                    if (Intrinsics.f(j21, j14) < 0) {
                        j21 = (Long.MAX_VALUE - j19) + j20;
                    }
                    long j22 = j12;
                    long j23 = j18;
                    C4479d c4479d = null;
                    while (true) {
                        if (Intrinsics.f(j22, j21) >= 0) {
                            jArr = jArr5;
                            j11 = j22;
                            j16 = j15;
                            break;
                        }
                        if (j15 != 0) {
                            if (c4479d == null) {
                                c4479d = new C4479d(jArr5);
                            }
                            int i12 = 0;
                            while (i12 < i10) {
                                if ((j15 & (1 << i12)) != 0) {
                                    jArr4 = jArr5;
                                    ((C5244B) c4479d.f53358b).a(i12 + j22);
                                } else {
                                    jArr4 = jArr5;
                                }
                                i12++;
                                jArr5 = jArr4;
                                i10 = 64;
                            }
                        }
                        long[] jArr7 = jArr5;
                        if (j23 == 0) {
                            j11 = j21;
                            jArr = jArr7;
                            break;
                        }
                        j22 += j17;
                        jArr5 = jArr7;
                        j15 = j23;
                        i10 = 64;
                        j23 = 0;
                    }
                    if (c4479d != null) {
                        C5244B c5244b = (C5244B) c4479d.f53358b;
                        int i13 = c5244b.f57942b;
                        if (i13 == 0) {
                            jArr3 = null;
                        } else {
                            long[] jArr8 = new long[i13];
                            long[] jArr9 = c5244b.f57941a;
                            for (int i14 = 0; i14 < i13; i14++) {
                                jArr8[i14] = jArr9[i14];
                            }
                            jArr3 = jArr8;
                        }
                        if (jArr3 != null) {
                            jArr2 = jArr3;
                            return new l(j23, j16, j11, jArr2).t(j10);
                        }
                    }
                    jArr2 = jArr;
                    return new l(j23, j16, j11, jArr2).t(j10);
                }
            } else {
                long j24 = 1 << (((int) j13) - 64);
                if ((j18 & j24) == 0) {
                    return new l(j18 | j24, this.f54455b, this.f54456c, this.f54457d);
                }
            }
        } else {
            long j25 = 1 << ((int) j13);
            if ((j15 & j25) == 0) {
                return new l(this.f54454a, j15 | j25, this.f54456c, this.f54457d);
            }
        }
        return this;
    }

    public final String toString() {
        int collectionSizeOrDefault;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(this, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = iterator();
        while (true) {
            al.l lVar = (al.l) it;
            if (!lVar.hasNext()) {
                break;
            }
            arrayList.add(String.valueOf(((Number) lVar.next()).longValue()));
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append((CharSequence) "");
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = arrayList.get(i11);
            i10++;
            if (i10 > 1) {
                sb3.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb3.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb3.append(((Character) obj).charValue());
            } else {
                sb3.append((CharSequence) obj.toString());
            }
        }
        sb3.append((CharSequence) "");
        sb2.append(sb3.toString());
        sb2.append(']');
        return sb2.toString();
    }
}
