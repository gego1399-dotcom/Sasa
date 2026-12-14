package m0;

import androidx.room.I;
import h0.AbstractC3491j0;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import o0.C4462a;
import o0.C4463b;

/* renamed from: m0.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4189j {

    /* renamed from: e, reason: collision with root package name */
    public static final C4189j f51585e = new C4189j(0, 0, new Object[0], null);

    /* renamed from: a, reason: collision with root package name */
    public int f51586a;

    /* renamed from: b, reason: collision with root package name */
    public int f51587b;

    /* renamed from: c, reason: collision with root package name */
    public final C4463b f51588c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f51589d;

    public C4189j(int i10, int i11, Object[] objArr, C4463b c4463b) {
        this.f51586a = i10;
        this.f51587b = i11;
        this.f51588c = c4463b;
        this.f51589d = objArr;
    }

    public static C4189j j(int i10, Object obj, Object obj2, int i11, Object obj3, Object obj4, int i12, C4463b c4463b) {
        if (i12 > 30) {
            return new C4189j(0, 0, new Object[]{obj, obj2, obj3, obj4}, c4463b);
        }
        int G5 = K0.c.G(i10, i12);
        int G10 = K0.c.G(i11, i12);
        if (G5 != G10) {
            return new C4189j((1 << G5) | (1 << G10), 0, G5 < G10 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c4463b);
        }
        return new C4189j(0, 1 << G5, new Object[]{j(i10, obj, obj2, i11, obj3, obj4, i12 + 5, c4463b)}, c4463b);
    }

    public final Object[] a(int i10, int i11, int i12, Object obj, Object obj2, int i13, C4463b c4463b) {
        Object obj3 = this.f51589d[i10];
        C4189j j10 = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i10), i12, obj, obj2, i13 + 5, c4463b);
        int t9 = t(i11);
        int i14 = t9 + 1;
        Object[] objArr = this.f51589d;
        Object[] objArr2 = new Object[objArr.length - 1];
        ArraysKt.y(0, i10, 6, objArr, objArr2);
        ArraysKt.u(i10, i10 + 2, i14, objArr, objArr2);
        objArr2[t9 - 1] = j10;
        ArraysKt.u(t9, i14, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.f51587b == 0) {
            return this.f51589d.length / 2;
        }
        int bitCount = Integer.bitCount(this.f51586a);
        int length = this.f51589d.length;
        for (int i10 = bitCount * 2; i10 < length; i10++) {
            bitCount += s(i10).b();
        }
        return bitCount;
    }

    public final boolean c(Object obj) {
        Qj.e N12 = I.N1(2, I.U1(0, this.f51589d.length));
        int i10 = N12.f12957a;
        int i11 = N12.f12958b;
        int i12 = N12.f12959c;
        if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
            while (!Intrinsics.areEqual(obj, this.f51589d[i10])) {
                if (i10 != i11) {
                    i10 += i12;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i10, int i11, Object obj) {
        int G5 = 1 << K0.c.G(i10, i11);
        if (h(G5)) {
            return Intrinsics.areEqual(obj, this.f51589d[f(G5)]);
        }
        if (!i(G5)) {
            return false;
        }
        C4189j s6 = s(t(G5));
        return i11 == 30 ? s6.c(obj) : s6.d(i10, i11 + 5, obj);
    }

    public final boolean e(C4189j c4189j) {
        if (this == c4189j) {
            return true;
        }
        if (this.f51587b == c4189j.f51587b && this.f51586a == c4189j.f51586a) {
            int length = this.f51589d.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (this.f51589d[i10] == c4189j.f51589d[i10]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i10) {
        return Integer.bitCount((i10 - 1) & this.f51586a) * 2;
    }

    public final Object g(int i10, int i11, Object obj) {
        int G5 = 1 << K0.c.G(i10, i11);
        if (h(G5)) {
            int f6 = f(G5);
            if (Intrinsics.areEqual(obj, this.f51589d[f6])) {
                return x(f6);
            }
            return null;
        }
        if (!i(G5)) {
            return null;
        }
        C4189j s6 = s(t(G5));
        if (i11 != 30) {
            return s6.g(i10, i11 + 5, obj);
        }
        Qj.e N12 = I.N1(2, I.U1(0, s6.f51589d.length));
        int i12 = N12.f12957a;
        int i13 = N12.f12958b;
        int i14 = N12.f12959c;
        if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
            return null;
        }
        while (!Intrinsics.areEqual(obj, s6.f51589d[i12])) {
            if (i12 == i13) {
                return null;
            }
            i12 += i14;
        }
        return s6.x(i12);
    }

    public final boolean h(int i10) {
        return (i10 & this.f51586a) != 0;
    }

    public final boolean i(int i10) {
        return (i10 & this.f51587b) != 0;
    }

    public final C4189j k(int i10, p0.e eVar) {
        eVar.i(eVar.f53789e - 1);
        eVar.f53787c = x(i10);
        Object[] objArr = this.f51589d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f51588c != eVar.f53785a) {
            return new C4189j(0, 0, K0.c.l(i10, objArr), eVar.f53785a);
        }
        this.f51589d = K0.c.l(i10, objArr);
        return this;
    }

    public final C4189j l(int i10, Object obj, Object obj2, int i11, p0.e eVar) {
        p0.e eVar2;
        C4189j l10;
        int G5 = 1 << K0.c.G(i10, i11);
        boolean h6 = h(G5);
        C4463b c4463b = this.f51588c;
        if (h6) {
            int f6 = f(G5);
            if (!Intrinsics.areEqual(obj, this.f51589d[f6])) {
                eVar.i(eVar.f53789e + 1);
                C4463b c4463b2 = eVar.f53785a;
                if (c4463b != c4463b2) {
                    return new C4189j(this.f51586a ^ G5, this.f51587b | G5, a(f6, G5, i10, obj, obj2, i11, c4463b2), c4463b2);
                }
                this.f51589d = a(f6, G5, i10, obj, obj2, i11, c4463b2);
                this.f51586a ^= G5;
                this.f51587b |= G5;
                return this;
            }
            eVar.f53787c = x(f6);
            if (x(f6) == obj2) {
                return this;
            }
            if (c4463b == eVar.f53785a) {
                this.f51589d[f6 + 1] = obj2;
                return this;
            }
            eVar.f53788d++;
            Object[] objArr = this.f51589d;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.c(copyOf, "copyOf(...)");
            copyOf[f6 + 1] = obj2;
            return new C4189j(this.f51586a, this.f51587b, copyOf, eVar.f53785a);
        }
        if (!i(G5)) {
            eVar.i(eVar.f53789e + 1);
            C4463b c4463b3 = eVar.f53785a;
            int f10 = f(G5);
            if (c4463b != c4463b3) {
                return new C4189j(this.f51586a | G5, this.f51587b, K0.c.j(f10, obj, obj2, this.f51589d), c4463b3);
            }
            this.f51589d = K0.c.j(f10, obj, obj2, this.f51589d);
            this.f51586a |= G5;
            return this;
        }
        int t9 = t(G5);
        C4189j s6 = s(t9);
        if (i11 == 30) {
            Qj.e N12 = I.N1(2, I.U1(0, s6.f51589d.length));
            int i12 = N12.f12957a;
            int i13 = N12.f12958b;
            int i14 = N12.f12959c;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (!Intrinsics.areEqual(obj, s6.f51589d[i12])) {
                    if (i12 != i13) {
                        i12 += i14;
                    }
                }
                eVar.f53787c = s6.x(i12);
                if (s6.f51588c == eVar.f53785a) {
                    s6.f51589d[i12 + 1] = obj2;
                    l10 = s6;
                } else {
                    eVar.f53788d++;
                    Object[] objArr2 = s6.f51589d;
                    Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    Intrinsics.c(copyOf2, "copyOf(...)");
                    copyOf2[i12 + 1] = obj2;
                    l10 = new C4189j(0, 0, copyOf2, eVar.f53785a);
                }
                eVar2 = eVar;
            }
            eVar.i(eVar.f53789e + 1);
            l10 = new C4189j(0, 0, K0.c.j(0, obj, obj2, s6.f51589d), eVar.f53785a);
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            l10 = s6.l(i10, obj, obj2, i11 + 5, eVar2);
        }
        return s6 == l10 ? this : r(t9, l10, eVar2.f53785a);
    }

    public final C4189j m(C4189j c4189j, int i10, C4462a c4462a, p0.e eVar) {
        Object[] objArr;
        C4189j j10;
        if (this == c4189j) {
            c4462a.f53317a += b();
            return this;
        }
        int i11 = 0;
        if (i10 > 30) {
            C4463b c4463b = eVar.f53785a;
            int i12 = c4189j.f51587b;
            Object[] objArr2 = this.f51589d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + c4189j.f51589d.length);
            Intrinsics.c(copyOf, "copyOf(...)");
            int length = this.f51589d.length;
            Qj.e N12 = I.N1(2, I.U1(0, c4189j.f51589d.length));
            int i13 = N12.f12957a;
            int i14 = N12.f12958b;
            int i15 = N12.f12959c;
            if ((i15 > 0 && i13 <= i14) || (i15 < 0 && i14 <= i13)) {
                while (true) {
                    if (c(c4189j.f51589d[i13])) {
                        c4462a.f53317a++;
                    } else {
                        Object[] objArr3 = c4189j.f51589d;
                        copyOf[length] = objArr3[i13];
                        copyOf[length + 1] = objArr3[i13 + 1];
                        length += 2;
                    }
                    if (i13 == i14) {
                        break;
                    }
                    i13 += i15;
                }
            }
            if (length != this.f51589d.length) {
                if (length == c4189j.f51589d.length) {
                    return c4189j;
                }
                if (length == copyOf.length) {
                    return new C4189j(0, 0, copyOf, c4463b);
                }
                Object[] copyOf2 = Arrays.copyOf(copyOf, length);
                Intrinsics.c(copyOf2, "copyOf(...)");
                return new C4189j(0, 0, copyOf2, c4463b);
            }
        } else {
            int i16 = this.f51587b | c4189j.f51587b;
            int i17 = this.f51586a;
            int i18 = c4189j.f51586a;
            int i19 = (i17 ^ i18) & (~i16);
            int i20 = i17 & i18;
            int i21 = i19;
            while (i20 != 0) {
                int lowestOneBit = Integer.lowestOneBit(i20);
                if (Intrinsics.areEqual(this.f51589d[f(lowestOneBit)], c4189j.f51589d[c4189j.f(lowestOneBit)])) {
                    i21 |= lowestOneBit;
                } else {
                    i16 |= lowestOneBit;
                }
                i20 ^= lowestOneBit;
            }
            if ((i16 & i21) != 0) {
                AbstractC3491j0.b("Check failed.");
            }
            C4189j c4189j2 = (Intrinsics.areEqual(this.f51588c, eVar.f53785a) && this.f51586a == i21 && this.f51587b == i16) ? this : new C4189j(i21, i16, new Object[Integer.bitCount(i16) + (Integer.bitCount(i21) * 2)], null);
            int i22 = i16;
            int i23 = 0;
            while (i22 != 0) {
                int lowestOneBit2 = Integer.lowestOneBit(i22);
                Object[] objArr4 = c4189j2.f51589d;
                int length2 = (objArr4.length - 1) - i23;
                if (i(lowestOneBit2)) {
                    j10 = s(t(lowestOneBit2));
                    if (c4189j.i(lowestOneBit2)) {
                        j10 = j10.m(c4189j.s(c4189j.t(lowestOneBit2)), i10 + 5, c4462a, eVar);
                        objArr = objArr4;
                    } else if (c4189j.h(lowestOneBit2)) {
                        int f6 = c4189j.f(lowestOneBit2);
                        Object obj = c4189j.f51589d[f6];
                        Object x10 = c4189j.x(f6);
                        int i24 = eVar.f53789e;
                        objArr = objArr4;
                        j10 = j10.l(obj != null ? obj.hashCode() : i11, obj, x10, i10 + 5, eVar);
                        if (eVar.f53789e == i24) {
                            c4462a.f53317a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (c4189j.i(lowestOneBit2)) {
                        C4189j s6 = c4189j.s(c4189j.t(lowestOneBit2));
                        if (h(lowestOneBit2)) {
                            int f10 = f(lowestOneBit2);
                            Object obj2 = this.f51589d[f10];
                            int i25 = i10 + 5;
                            if (s6.d(obj2 != null ? obj2.hashCode() : 0, i25, obj2)) {
                                c4462a.f53317a++;
                            } else {
                                j10 = s6.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(f10), i25, eVar);
                            }
                        }
                        j10 = s6;
                    } else {
                        int f11 = f(lowestOneBit2);
                        Object obj3 = this.f51589d[f11];
                        Object x11 = x(f11);
                        int f12 = c4189j.f(lowestOneBit2);
                        Object obj4 = c4189j.f51589d[f12];
                        j10 = j(obj3 != null ? obj3.hashCode() : 0, obj3, x11, obj4 != null ? obj4.hashCode() : 0, obj4, c4189j.x(f12), i10 + 5, eVar.f53785a);
                    }
                }
                objArr[length2] = j10;
                i23++;
                i22 ^= lowestOneBit2;
                i11 = 0;
            }
            int i26 = 0;
            while (i21 != 0) {
                int lowestOneBit3 = Integer.lowestOneBit(i21);
                int i27 = i26 * 2;
                if (c4189j.h(lowestOneBit3)) {
                    int f13 = c4189j.f(lowestOneBit3);
                    Object[] objArr5 = c4189j2.f51589d;
                    objArr5[i27] = c4189j.f51589d[f13];
                    objArr5[i27 + 1] = c4189j.x(f13);
                    if (h(lowestOneBit3)) {
                        c4462a.f53317a++;
                    }
                } else {
                    int f14 = f(lowestOneBit3);
                    Object[] objArr6 = c4189j2.f51589d;
                    objArr6[i27] = this.f51589d[f14];
                    objArr6[i27 + 1] = x(f14);
                }
                i26++;
                i21 ^= lowestOneBit3;
            }
            if (!e(c4189j2)) {
                return c4189j.e(c4189j2) ? c4189j : c4189j2;
            }
        }
        return this;
    }

    public final C4189j n(int i10, Object obj, int i11, p0.e eVar) {
        C4189j n;
        int G5 = 1 << K0.c.G(i10, i11);
        if (h(G5)) {
            int f6 = f(G5);
            if (Intrinsics.areEqual(obj, this.f51589d[f6])) {
                return p(f6, G5, eVar);
            }
        } else if (i(G5)) {
            int t9 = t(G5);
            C4189j s6 = s(t9);
            if (i11 == 30) {
                Qj.e N12 = I.N1(2, I.U1(0, s6.f51589d.length));
                int i12 = N12.f12957a;
                int i13 = N12.f12958b;
                int i14 = N12.f12959c;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (!Intrinsics.areEqual(obj, s6.f51589d[i12])) {
                        if (i12 != i13) {
                            i12 += i14;
                        }
                    }
                    n = s6.k(i12, eVar);
                }
                n = s6;
                break;
            }
            n = s6.n(i10, obj, i11 + 5, eVar);
            return q(s6, n, t9, G5, eVar.f53785a);
        }
        return this;
    }

    public final C4189j o(int i10, Object obj, Object obj2, int i11, p0.e eVar) {
        C4189j c4189j;
        C4189j o3;
        int G5 = 1 << K0.c.G(i10, i11);
        if (h(G5)) {
            int f6 = f(G5);
            if (Intrinsics.areEqual(obj, this.f51589d[f6]) && Intrinsics.areEqual(obj2, x(f6))) {
                return p(f6, G5, eVar);
            }
        } else if (i(G5)) {
            int t9 = t(G5);
            C4189j s6 = s(t9);
            if (i11 == 30) {
                Qj.e N12 = I.N1(2, I.U1(0, s6.f51589d.length));
                int i12 = N12.f12957a;
                int i13 = N12.f12958b;
                int i14 = N12.f12959c;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (true) {
                        if (!Intrinsics.areEqual(obj, s6.f51589d[i12]) || !Intrinsics.areEqual(obj2, s6.x(i12))) {
                            if (i12 == i13) {
                                break;
                            }
                            i12 += i14;
                        } else {
                            o3 = s6.k(i12, eVar);
                            break;
                        }
                    }
                    c4189j = s6;
                }
                o3 = s6;
                c4189j = s6;
            } else {
                c4189j = s6;
                o3 = c4189j.o(i10, obj, obj2, i11 + 5, eVar);
            }
            return q(c4189j, o3, t9, G5, eVar.f53785a);
        }
        return this;
    }

    public final C4189j p(int i10, int i11, p0.e eVar) {
        eVar.i(eVar.f53789e - 1);
        eVar.f53787c = x(i10);
        Object[] objArr = this.f51589d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f51588c != eVar.f53785a) {
            return new C4189j(i11 ^ this.f51586a, this.f51587b, K0.c.l(i10, objArr), eVar.f53785a);
        }
        this.f51589d = K0.c.l(i10, objArr);
        this.f51586a ^= i11;
        return this;
    }

    public final C4189j q(C4189j c4189j, C4189j c4189j2, int i10, int i11, C4463b c4463b) {
        C4463b c4463b2 = this.f51588c;
        if (c4189j2 != null) {
            return (c4463b2 == c4463b || c4189j != c4189j2) ? r(i10, c4189j2, c4463b) : this;
        }
        Object[] objArr = this.f51589d;
        if (objArr.length == 1) {
            return null;
        }
        if (c4463b2 != c4463b) {
            return new C4189j(this.f51586a, i11 ^ this.f51587b, K0.c.m(i10, objArr), c4463b);
        }
        this.f51589d = K0.c.m(i10, objArr);
        this.f51587b ^= i11;
        return this;
    }

    public final C4189j r(int i10, C4189j c4189j, C4463b c4463b) {
        Object[] objArr = this.f51589d;
        if (objArr.length == 1 && c4189j.f51589d.length == 2 && c4189j.f51587b == 0) {
            c4189j.f51586a = this.f51587b;
            return c4189j;
        }
        if (this.f51588c == c4463b) {
            objArr[i10] = c4189j;
            return this;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.c(copyOf, "copyOf(...)");
        copyOf[i10] = c4189j;
        return new C4189j(this.f51586a, this.f51587b, copyOf, c4463b);
    }

    public final C4189j s(int i10) {
        Object obj = this.f51589d[i10];
        Intrinsics.b(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (C4189j) obj;
    }

    public final int t(int i10) {
        return (this.f51589d.length - 1) - Integer.bitCount((i10 - 1) & this.f51587b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d9, code lost:
    
        if (r14 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e5, code lost:
    
        r14.f2541c = w(r12, r4, (m0.C4189j) r14.f2541c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ef, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e2, code lost:
    
        if (r14 == null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final C3.h u(java.lang.Object r12, int r13, java.lang.Object r14, int r15) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.C4189j.u(java.lang.Object, int, java.lang.Object, int):C3.h");
    }

    public final C4189j v(int i10, int i11, Object obj) {
        C4189j v10;
        int G5 = 1 << K0.c.G(i10, i11);
        if (h(G5)) {
            int f6 = f(G5);
            if (Intrinsics.areEqual(obj, this.f51589d[f6])) {
                Object[] objArr = this.f51589d;
                if (objArr.length != 2) {
                    return new C4189j(this.f51586a ^ G5, this.f51587b, K0.c.l(f6, objArr), null);
                }
                return null;
            }
            return this;
        }
        if (i(G5)) {
            int t9 = t(G5);
            C4189j s6 = s(t9);
            if (i11 == 30) {
                Qj.e N12 = I.N1(2, I.U1(0, s6.f51589d.length));
                int i12 = N12.f12957a;
                int i13 = N12.f12958b;
                int i14 = N12.f12959c;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (!Intrinsics.areEqual(obj, s6.f51589d[i12])) {
                        if (i12 != i13) {
                            i12 += i14;
                        }
                    }
                    Object[] objArr2 = s6.f51589d;
                    v10 = objArr2.length == 2 ? null : new C4189j(0, 0, K0.c.l(i12, objArr2), null);
                }
                v10 = s6;
                break;
            }
            v10 = s6.v(i10, i11 + 5, obj);
            if (v10 == null) {
                Object[] objArr3 = this.f51589d;
                if (objArr3.length != 1) {
                    return new C4189j(this.f51586a, G5 ^ this.f51587b, K0.c.m(t9, objArr3), null);
                }
                return null;
            }
            if (s6 != v10) {
                return w(t9, G5, v10);
            }
        }
        return this;
    }

    public final C4189j w(int i10, int i11, C4189j c4189j) {
        Object[] objArr = c4189j.f51589d;
        if (objArr.length != 2 || c4189j.f51587b != 0) {
            Object[] objArr2 = this.f51589d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
            Intrinsics.c(copyOf, "copyOf(...)");
            copyOf[i10] = c4189j;
            return new C4189j(this.f51586a, this.f51587b, copyOf, null);
        }
        if (this.f51589d.length == 1) {
            c4189j.f51586a = this.f51587b;
            return c4189j;
        }
        int f6 = f(i11);
        Object[] objArr3 = this.f51589d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        Intrinsics.c(copyOf2, "copyOf(...)");
        ArraysKt.u(i10 + 2, i10 + 1, objArr3.length, copyOf2, copyOf2);
        ArraysKt.u(f6 + 2, f6, i10, copyOf2, copyOf2);
        copyOf2[f6] = obj;
        copyOf2[f6 + 1] = obj2;
        return new C4189j(this.f51586a ^ i11, i11 ^ this.f51587b, copyOf2, null);
    }

    public final Object x(int i10) {
        return this.f51589d[i10 + 1];
    }
}
