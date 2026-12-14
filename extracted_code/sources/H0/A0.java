package h0;

import S0.C0889y;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import y.C5248F;

/* loaded from: classes3.dex */
public final class A0 {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f45684a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f45685b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f45686c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f45687d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f45688e;

    /* renamed from: f, reason: collision with root package name */
    public y.z f45689f;

    /* renamed from: g, reason: collision with root package name */
    public int f45690g;

    /* renamed from: h, reason: collision with root package name */
    public int f45691h;

    /* renamed from: i, reason: collision with root package name */
    public int f45692i;

    /* renamed from: j, reason: collision with root package name */
    public int f45693j;

    /* renamed from: k, reason: collision with root package name */
    public int f45694k;

    /* renamed from: l, reason: collision with root package name */
    public int f45695l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f45696o;

    /* renamed from: p, reason: collision with root package name */
    public final C0889y f45697p;

    /* renamed from: q, reason: collision with root package name */
    public final C0889y f45698q;

    /* renamed from: r, reason: collision with root package name */
    public final C0889y f45699r;

    /* renamed from: s, reason: collision with root package name */
    public y.z f45700s;

    /* renamed from: t, reason: collision with root package name */
    public int f45701t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f45702v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f45703w;

    /* renamed from: x, reason: collision with root package name */
    public y.y f45704x;

    public A0(x0 x0Var) {
        this.f45684a = x0Var;
        int[] iArr = x0Var.f45979a;
        this.f45685b = iArr;
        Object[] objArr = x0Var.f45981c;
        this.f45686c = objArr;
        this.f45687d = x0Var.f45987i;
        this.f45688e = x0Var.f45988j;
        this.f45689f = x0Var.f45989k;
        int i10 = x0Var.f45980b;
        this.f45690g = i10;
        this.f45691h = (iArr.length / 5) - i10;
        int i11 = x0Var.f45982d;
        this.f45694k = i11;
        this.f45695l = objArr.length - i11;
        this.m = i10;
        this.f45697p = new C0889y();
        this.f45698q = new C0889y();
        this.f45699r = new C0889y();
        this.u = i10;
        this.f45702v = -1;
    }

    public static int i(int i10, int i11, int i12, int i13) {
        return i10 > i11 ? -(((i13 - i12) - i10) + 1) : i10;
    }

    public static void y(A0 a02) {
        int i10 = a02.f45702v;
        int r5 = a02.r(i10);
        int[] iArr = a02.f45685b;
        int i11 = (r5 * 5) + 1;
        int i12 = iArr[i11];
        if ((i12 & 134217728) != 0) {
            return;
        }
        int i13 = (i12 & (-134217729)) | 134217728;
        iArr[i11] = i13;
        if ((67108864 & i13) != 0) {
            return;
        }
        a02.S(a02.D(i10, iArr));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        r2 = r8.f45685b;
        r3 = r9 * 5;
        r4 = r0 * 5;
        r5 = r1 * 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r9 >= r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        kotlin.collections.ArraysKt.v(r4 + r3, r3, r2, r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        kotlin.collections.ArraysKt.v(r5, r5 + r4, r2, r2, r3 + r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(int r9) {
        /*
            r8 = this;
            int r0 = r8.f45691h
            int r1 = r8.f45690g
            if (r1 == r9) goto Lad
            java.util.ArrayList r2 = r8.f45687d
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L5b
            int r2 = r8.f45691h
            int r3 = r8.o()
            int r3 = r3 - r2
            if (r1 >= r9) goto L39
            java.util.ArrayList r2 = r8.f45687d
            int r2 = h0.z0.b(r2, r1, r3)
        L1d:
            java.util.ArrayList r4 = r8.f45687d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList r4 = r8.f45687d
            java.lang.Object r4 = r4.get(r2)
            h0.a r4 = (h0.C3472a) r4
            int r5 = r4.f45780a
            if (r5 >= 0) goto L5b
            int r5 = r5 + r3
            if (r5 >= r9) goto L5b
            r4.f45780a = r5
            int r2 = r2 + 1
            goto L1d
        L39:
            java.util.ArrayList r2 = r8.f45687d
            int r2 = h0.z0.b(r2, r9, r3)
        L3f:
            java.util.ArrayList r4 = r8.f45687d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList r4 = r8.f45687d
            java.lang.Object r4 = r4.get(r2)
            h0.a r4 = (h0.C3472a) r4
            int r5 = r4.f45780a
            if (r5 < 0) goto L5b
            int r5 = r3 - r5
            int r5 = -r5
            r4.f45780a = r5
            int r2 = r2 + 1
            goto L3f
        L5b:
            if (r0 <= 0) goto L72
            int[] r2 = r8.f45685b
            int r3 = r9 * 5
            int r4 = r0 * 5
            int r5 = r1 * 5
            if (r9 >= r1) goto L6c
            int r4 = r4 + r3
            kotlin.collections.ArraysKt.v(r4, r3, r2, r2, r5)
            goto L72
        L6c:
            int r6 = r5 + r4
            int r3 = r3 + r4
            kotlin.collections.ArraysKt.v(r5, r6, r2, r2, r3)
        L72:
            if (r9 >= r1) goto L76
            int r1 = r9 + r0
        L76:
            int r2 = r8.o()
            if (r1 >= r2) goto L7d
            goto L82
        L7d:
            java.lang.String r3 = "Check failed"
            h0.AbstractC3508t.c(r3)
        L82:
            if (r1 >= r2) goto Lad
            int[] r3 = r8.f45685b
            int r4 = r1 * 5
            int r4 = r4 + 2
            r3 = r3[r4]
            r5 = -2
            if (r3 <= r5) goto L91
            r6 = r3
            goto L97
        L91:
            int r6 = r8.p()
            int r6 = r6 + r3
            int r6 = r6 - r5
        L97:
            if (r6 >= r9) goto L9a
            goto La1
        L9a:
            int r7 = r8.p()
            int r7 = r7 - r6
            int r7 = r7 - r5
            int r6 = -r7
        La1:
            if (r6 == r3) goto La7
            int[] r3 = r8.f45685b
            r3[r4] = r6
        La7:
            int r1 = r1 + 1
            if (r1 != r9) goto L82
            int r1 = r1 + r0
            goto L82
        Lad:
            r8.f45690g = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.A0.A(int):void");
    }

    public final void B(int i10, int i11) {
        int i12 = this.f45695l;
        int i13 = this.f45694k;
        int i14 = this.m;
        if (i13 != i10) {
            Object[] objArr = this.f45686c;
            if (i10 < i13) {
                System.arraycopy(objArr, i10, objArr, i10 + i12, i13 - i10);
            } else {
                int i15 = i13 + i12;
                System.arraycopy(objArr, i15, objArr, i13, (i10 + i12) - i15);
            }
        }
        int min = Math.min(i11 + 1, p());
        if (i14 != min) {
            int length = this.f45686c.length - i12;
            if (min < i14) {
                int r5 = r(min);
                int r6 = r(i14);
                int i16 = this.f45690g;
                while (r5 < r6) {
                    int i17 = (r5 * 5) + 4;
                    int i18 = this.f45685b[i17];
                    if (!(i18 >= 0)) {
                        AbstractC3508t.c("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f45685b[i17] = -((length - i18) + 1);
                    r5++;
                    if (r5 == i16) {
                        r5 += this.f45691h;
                    }
                }
            } else {
                int r7 = r(i14);
                int r10 = r(min);
                while (r7 < r10) {
                    int i19 = (r7 * 5) + 4;
                    int i20 = this.f45685b[i19];
                    if (!(i20 < 0)) {
                        AbstractC3508t.c("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f45685b[i19] = i20 + length + 1;
                    r7++;
                    if (r7 == this.f45690g) {
                        r7 += this.f45691h;
                    }
                }
            }
            this.m = min;
        }
        this.f45694k = i10;
    }

    public final Object C(int i10) {
        int r5 = r(i10);
        int[] iArr = this.f45685b;
        if ((iArr[(r5 * 5) + 1] & 1073741824) != 0) {
            return this.f45686c[h(g(r5, iArr))];
        }
        return null;
    }

    public final int D(int i10, int[] iArr) {
        int i11 = iArr[(r(i10) * 5) + 2];
        return i11 > -2 ? i11 : (p() + i11) - (-2);
    }

    public final Object E(Object obj) {
        if (this.n > 0) {
            w(1, this.f45702v);
        }
        Object[] objArr = this.f45686c;
        int i10 = this.f45692i;
        this.f45692i = i10 + 1;
        Object obj2 = objArr[h(i10)];
        if (this.f45692i > this.f45693j) {
            AbstractC3508t.c("Writing to an invalid slot");
        }
        this.f45686c[h(this.f45692i - 1)] = obj;
        return obj2;
    }

    public final void F() {
        int i10;
        y.y yVar = this.f45704x;
        if (yVar != null) {
            while (yVar.f57932b != 0) {
                int s6 = C3474b.s(yVar);
                int r5 = r(s6);
                int i11 = s6 + 1;
                int t9 = t(s6) + s6;
                while (true) {
                    if (i11 >= t9) {
                        i10 = 0;
                        break;
                    } else {
                        if ((this.f45685b[(r(i11) * 5) + 1] & 201326592) != 0) {
                            i10 = 1;
                            break;
                        }
                        i11 += t(i11);
                    }
                }
                int[] iArr = this.f45685b;
                int i12 = (r5 * 5) + 1;
                int i13 = iArr[i12];
                if (((67108864 & i13) != 0 ? 1 : 0) != i10) {
                    iArr[i12] = (i10 << 26) | ((-67108865) & i13);
                    int D10 = D(s6, iArr);
                    if (D10 >= 0) {
                        C3474b.i(yVar, D10);
                    }
                }
            }
        }
    }

    public final boolean G() {
        if (!(this.n == 0)) {
            AbstractC3508t.c("Cannot remove group while inserting");
        }
        int i10 = this.f45701t;
        int i11 = this.f45692i;
        int g8 = g(r(i10), this.f45685b);
        int K5 = K();
        N(this.f45702v);
        y.y yVar = this.f45704x;
        if (yVar != null) {
            while (true) {
                int i12 = yVar.f57932b;
                if (i12 == 0) {
                    break;
                }
                if (i12 == 0) {
                    pj.c.i("IntList is empty.");
                    throw null;
                }
                if (yVar.f57931a[0] < i10) {
                    break;
                }
                C3474b.s(yVar);
            }
        }
        boolean H4 = H(i10, this.f45701t - i10);
        I(g8, this.f45692i - g8, i10 - 1);
        this.f45701t = i10;
        this.f45692i = i11;
        this.f45696o -= K5;
        return H4;
    }

    public final boolean H(int i10, int i11) {
        if (i11 > 0) {
            ArrayList arrayList = this.f45687d;
            A(i10);
            if (!arrayList.isEmpty()) {
                HashMap hashMap = this.f45688e;
                int i12 = i10 + i11;
                int b7 = z0.b(this.f45687d, i12, o() - this.f45691h);
                if (b7 >= this.f45687d.size()) {
                    b7--;
                }
                int i13 = b7 + 1;
                int i14 = 0;
                while (b7 >= 0) {
                    C3472a c3472a = (C3472a) this.f45687d.get(b7);
                    int c2 = c(c3472a);
                    if (c2 < i10) {
                        break;
                    }
                    if (c2 < i12) {
                        c3472a.f45780a = LinearLayoutManager.INVALID_OFFSET;
                        if (hashMap != null) {
                        }
                        if (i14 == 0) {
                            i14 = b7 + 1;
                        }
                        i13 = b7;
                    }
                    b7--;
                }
                r0 = i13 < i14;
                if (r0) {
                    this.f45687d.subList(i13, i14).clear();
                }
            }
            this.f45690g = i10;
            this.f45691h += i11;
            int i15 = this.m;
            if (i15 > i10) {
                this.m = Math.max(i10, i15 - i11);
            }
            int i16 = this.u;
            if (i16 >= this.f45690g) {
                this.u = i16 - i11;
            }
            int i17 = this.f45702v;
            if (i17 >= 0 && (this.f45685b[(r(i17) * 5) + 1] & 67108864) != 0) {
                S(i17);
            }
        }
        return r0;
    }

    public final void I(int i10, int i11, int i12) {
        if (i11 > 0) {
            int i13 = this.f45695l;
            int i14 = i10 + i11;
            B(i14, i12);
            this.f45694k = i10;
            this.f45695l = i13 + i11;
            ArraysKt.E(i10, i14, null, this.f45686c);
            int i15 = this.f45693j;
            if (i15 >= i10) {
                this.f45693j = i15 - i11;
            }
        }
    }

    public final Object J(int i10, int i11, Object obj) {
        int M8 = M(r(i10), this.f45685b);
        int g8 = g(r(i10 + 1), this.f45685b);
        int i12 = M8 + i11;
        if (i12 < M8 || i12 >= g8) {
            AbstractC3508t.c("Write to an invalid slot index " + i11 + " for group " + i10);
        }
        int h6 = h(i12);
        Object[] objArr = this.f45686c;
        Object obj2 = objArr[h6];
        objArr[h6] = obj;
        return obj2;
    }

    public final int K() {
        int r5 = r(this.f45701t);
        int a2 = z0.a(r5, this.f45685b) + this.f45701t;
        this.f45701t = a2;
        this.f45692i = g(r(a2), this.f45685b);
        int i10 = this.f45685b[(r5 * 5) + 1];
        if ((1073741824 & i10) != 0) {
            return 1;
        }
        return i10 & 67108863;
    }

    public final void L() {
        int i10 = this.u;
        this.f45701t = i10;
        this.f45692i = g(r(i10), this.f45685b);
    }

    public final int M(int i10, int[] iArr) {
        if (i10 >= o()) {
            return this.f45686c.length - this.f45695l;
        }
        int c2 = z0.c(i10, iArr);
        return c2 < 0 ? (this.f45686c.length - this.f45695l) + c2 + 1 : c2;
    }

    public final N N(int i10) {
        C3472a Q7;
        HashMap hashMap = this.f45688e;
        if (hashMap == null || (Q7 = Q(i10)) == null) {
            return null;
        }
        return (N) hashMap.get(Q7);
    }

    public final void O() {
        if (this.n != 0) {
            AbstractC3508t.c("Key must be supplied when inserting");
        }
        W w6 = C3498n.f45850a;
        P(0, w6, w6, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(int i10, Object obj, Object obj2, boolean z5) {
        int i11;
        int i12 = this.f45702v;
        Object[] objArr = this.n > 0;
        this.f45699r.c(this.f45696o);
        W w6 = C3498n.f45850a;
        if (objArr == true) {
            int i13 = this.f45701t;
            int g8 = g(r(i13), this.f45685b);
            v(1);
            this.f45692i = g8;
            this.f45693j = g8;
            int r5 = r(i13);
            int i14 = obj != w6 ? 1 : 0;
            int i15 = (z5 || obj2 == w6) ? 0 : 1;
            int i16 = i(g8, this.f45694k, this.f45695l, this.f45686c.length);
            if (i16 >= 0 && this.m < i13) {
                i16 = -(((this.f45686c.length - this.f45695l) - i16) + 1);
            }
            int[] iArr = this.f45685b;
            int i17 = this.f45702v;
            int i18 = r5 * 5;
            iArr[i18] = i10;
            iArr[i18 + 1] = ((z5 ? 1 : 0) << 30) | (i14 << 29) | (i15 << 28);
            iArr[i18 + 2] = i17;
            iArr[i18 + 3] = 0;
            iArr[i18 + 4] = i16;
            int i19 = (z5 ? 1 : 0) + i14 + i15;
            if (i19 > 0) {
                w(i19, i13);
                Object[] objArr2 = this.f45686c;
                int i20 = this.f45692i;
                if (z5) {
                    objArr2[i20] = obj2;
                    i20++;
                }
                if (i14 != 0) {
                    objArr2[i20] = obj;
                    i20++;
                }
                if (i15 != 0) {
                    objArr2[i20] = obj2;
                    i20++;
                }
                this.f45692i = i20;
            }
            this.f45696o = 0;
            i11 = i13 + 1;
            this.f45702v = i13;
            this.f45701t = i11;
            if (i12 >= 0) {
                N(i12);
            }
        } else {
            this.f45697p.c(i12);
            this.f45698q.c((o() - this.f45691h) - this.u);
            int i21 = this.f45701t;
            int r6 = r(i21);
            if (!Intrinsics.areEqual(obj2, w6)) {
                if (z5) {
                    T(this.f45701t, obj2);
                } else {
                    R(obj2);
                }
            }
            this.f45692i = M(r6, this.f45685b);
            this.f45693j = g(r(this.f45701t + 1), this.f45685b);
            int[] iArr2 = this.f45685b;
            int i22 = r6 * 5;
            this.f45696o = iArr2[i22 + 1] & 67108863;
            this.f45702v = i21;
            this.f45701t = i21 + 1;
            i11 = i21 + iArr2[i22 + 3];
        }
        this.u = i11;
    }

    public final C3472a Q(int i10) {
        ArrayList arrayList;
        int e10;
        if (i10 < 0 || i10 >= p() || (e10 = z0.e((arrayList = this.f45687d), i10, p())) < 0) {
            return null;
        }
        return (C3472a) arrayList.get(e10);
    }

    public final void R(Object obj) {
        int r5 = r(this.f45701t);
        int i10 = (r5 * 5) + 1;
        if ((this.f45685b[i10] & 268435456) == 0) {
            AbstractC3508t.c("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.f45686c;
        int[] iArr = this.f45685b;
        objArr[h(Integer.bitCount(iArr[i10] >> 29) + g(r5, iArr))] = obj;
    }

    public final void S(int i10) {
        if (i10 >= 0) {
            y.y yVar = this.f45704x;
            if (yVar == null) {
                yVar = new y.y();
                this.f45704x = yVar;
            }
            C3474b.i(yVar, i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if ((r1[(r0 * 5) + 1] & 1073741824) != 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.r(r5)
            int[] r1 = r4.f45685b
            int r2 = r1.length
            if (r0 >= r2) goto L15
            int r2 = r0 * 5
            r3 = 1
            int r2 = r2 + r3
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto L15
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L2e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Updating the node of a group at "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " that was not created with as a node group"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            h0.AbstractC3508t.c(r5)
        L2e:
            java.lang.Object[] r5 = r4.f45686c
            int[] r1 = r4.f45685b
            int r0 = r4.g(r0, r1)
            int r0 = r4.h(r0)
            r5[r0] = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.A0.T(int, java.lang.Object):void");
    }

    public final void a(int i10) {
        boolean z5 = false;
        if (!(i10 >= 0)) {
            AbstractC3508t.c("Cannot seek backwards");
        }
        if (!(this.n <= 0)) {
            AbstractC3491j0.b("Cannot call seek() while inserting");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f45701t + i10;
        if (i11 >= this.f45702v && i11 <= this.u) {
            z5 = true;
        }
        if (!z5) {
            AbstractC3508t.c("Cannot seek outside the current group (" + this.f45702v + '-' + this.u + ')');
        }
        this.f45701t = i11;
        int g8 = g(r(i11), this.f45685b);
        this.f45692i = g8;
        this.f45693j = g8;
    }

    public final C3472a b(int i10) {
        ArrayList arrayList = this.f45687d;
        int e10 = z0.e(arrayList, i10, p());
        if (e10 >= 0) {
            return (C3472a) arrayList.get(e10);
        }
        if (i10 > this.f45690g) {
            i10 = -(p() - i10);
        }
        C3472a c3472a = new C3472a(i10);
        arrayList.add(-(e10 + 1), c3472a);
        return c3472a;
    }

    public final int c(C3472a c3472a) {
        int i10 = c3472a.f45780a;
        return i10 < 0 ? p() + i10 : i10;
    }

    public final void d() {
        int i10 = this.n;
        this.n = i10 + 1;
        if (i10 == 0) {
            this.f45698q.c((o() - this.f45691h) - this.u);
        }
    }

    public final void e(boolean z5) {
        this.f45703w = true;
        if (z5 && this.f45697p.f14897a == 0) {
            A(p());
            B(this.f45686c.length - this.f45695l, this.f45690g);
            int i10 = this.f45694k;
            Arrays.fill(this.f45686c, i10, this.f45695l + i10, (Object) null);
            F();
        }
        int[] iArr = this.f45685b;
        int i11 = this.f45690g;
        Object[] objArr = this.f45686c;
        int i12 = this.f45694k;
        ArrayList arrayList = this.f45687d;
        HashMap hashMap = this.f45688e;
        y.z zVar = this.f45689f;
        x0 x0Var = this.f45684a;
        if (!x0Var.f45985g) {
            AbstractC3491j0.a("Unexpected writer close()");
        }
        x0Var.f45985g = false;
        x0Var.f45979a = iArr;
        x0Var.f45980b = i11;
        x0Var.f45981c = objArr;
        x0Var.f45982d = i12;
        x0Var.f45987i = arrayList;
        x0Var.f45988j = hashMap;
        x0Var.f45989k = zVar;
    }

    public final int f(int i10) {
        return g(r(i10), this.f45685b);
    }

    public final int g(int i10, int[] iArr) {
        if (i10 >= o()) {
            return this.f45686c.length - this.f45695l;
        }
        int i11 = iArr[(i10 * 5) + 4];
        return i11 < 0 ? (this.f45686c.length - this.f45695l) + i11 + 1 : i11;
    }

    public final int h(int i10) {
        return (this.f45695l * (i10 < this.f45694k ? 0 : 1)) + i10;
    }

    public final void j() {
        C5248F c5248f;
        boolean z5 = this.n > 0;
        int i10 = this.f45701t;
        int i11 = this.u;
        int i12 = this.f45702v;
        int r5 = r(i12);
        int i13 = this.f45696o;
        int i14 = i10 - i12;
        int i15 = r5 * 5;
        int i16 = i15 + 1;
        boolean z6 = (this.f45685b[i16] & 1073741824) != 0;
        C0889y c0889y = this.f45699r;
        if (z5) {
            y.z zVar = this.f45700s;
            if (zVar != null && (c5248f = (C5248F) zVar.b(i12)) != null) {
                Object[] objArr = c5248f.f57893a;
                int i17 = c5248f.f57894b;
                for (int i18 = 0; i18 < i17; i18++) {
                    E(objArr[i18]);
                }
            }
            int[] iArr = this.f45685b;
            iArr[i15 + 3] = i14;
            z0.d(r5, i13, iArr);
            int b7 = c0889y.b();
            if (z6) {
                i13 = 1;
            }
            this.f45696o = b7 + i13;
            int D10 = D(i12, this.f45685b);
            this.f45702v = D10;
            int p10 = D10 < 0 ? p() : r(D10 + 1);
            int g8 = p10 >= 0 ? g(p10, this.f45685b) : 0;
            this.f45692i = g8;
            this.f45693j = g8;
            return;
        }
        if (i10 != i11) {
            AbstractC3508t.c("Expected to be at the end of a group");
        }
        int[] iArr2 = this.f45685b;
        int i19 = i15 + 3;
        int i20 = iArr2[i19];
        int i21 = iArr2[i16] & 67108863;
        iArr2[i19] = i14;
        z0.d(r5, i13, iArr2);
        int b8 = this.f45697p.b();
        this.u = (o() - this.f45691h) - this.f45698q.b();
        this.f45702v = b8;
        int D11 = D(i12, this.f45685b);
        int b10 = c0889y.b();
        this.f45696o = b10;
        if (D11 == b8) {
            this.f45696o = b10 + (z6 ? 0 : i13 - i21);
            return;
        }
        int i22 = i14 - i20;
        int i23 = z6 ? 0 : i13 - i21;
        if (i22 != 0 || i23 != 0) {
            while (D11 != 0 && D11 != b8 && (i23 != 0 || i22 != 0)) {
                int r6 = r(D11);
                if (i22 != 0) {
                    int[] iArr3 = this.f45685b;
                    int i24 = (r6 * 5) + 3;
                    iArr3[i24] = iArr3[i24] + i22;
                }
                if (i23 != 0) {
                    int[] iArr4 = this.f45685b;
                    z0.d(r6, (iArr4[(r6 * 5) + 1] & 67108863) + i23, iArr4);
                }
                int[] iArr5 = this.f45685b;
                if ((iArr5[(r6 * 5) + 1] & 1073741824) != 0) {
                    i23 = 0;
                }
                D11 = D(D11, iArr5);
            }
        }
        this.f45696o += i23;
    }

    public final void k() {
        if (this.n <= 0) {
            AbstractC3491j0.b("Unbalanced begin/end insert");
        }
        int i10 = this.n - 1;
        this.n = i10;
        if (i10 == 0) {
            if (this.f45699r.f14897a != this.f45697p.f14897a) {
                AbstractC3508t.c("startGroup/endGroup mismatch while inserting");
            }
            this.u = (o() - this.f45691h) - this.f45698q.b();
        }
    }

    public final void l(int i10) {
        boolean z5 = false;
        if (!(this.n <= 0)) {
            AbstractC3508t.c("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.f45702v;
        if (i11 != i10) {
            if (i10 >= i11 && i10 < this.u) {
                z5 = true;
            }
            if (!z5) {
                AbstractC3508t.c("Started group at " + i10 + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.f45701t;
            int i13 = this.f45692i;
            int i14 = this.f45693j;
            this.f45701t = i10;
            O();
            this.f45701t = i12;
            this.f45692i = i13;
            this.f45693j = i14;
        }
    }

    public final void m(int i10, int i11, int i12) {
        if (i10 >= this.f45690g) {
            i10 = -((p() - i10) + 2);
        }
        while (i12 < i11) {
            this.f45685b[(r(i12) * 5) + 2] = i10;
            int i13 = this.f45685b[(r(i12) * 5) + 3] + i12;
            m(i12, i13, i12 + 1);
            i12 = i13;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f0, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(int r20, kotlin.jvm.functions.Function2 r21) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.A0.n(int, kotlin.jvm.functions.Function2):void");
    }

    public final int o() {
        return this.f45685b.length / 5;
    }

    public final int p() {
        return o() - this.f45691h;
    }

    public final Object q(int i10) {
        int r5 = r(i10);
        int[] iArr = this.f45685b;
        int i11 = (r5 * 5) + 1;
        if ((iArr[i11] & 268435456) == 0) {
            return C3498n.f45850a;
        }
        return this.f45686c[Integer.bitCount(iArr[i11] >> 29) + g(r5, iArr)];
    }

    public final int r(int i10) {
        return (this.f45691h * (i10 < this.f45690g ? 0 : 1)) + i10;
    }

    public final Object s(int i10) {
        int r5 = r(i10);
        int[] iArr = this.f45685b;
        int i11 = r5 * 5;
        int i12 = iArr[i11 + 1];
        if ((536870912 & i12) == 0) {
            return null;
        }
        return this.f45686c[Integer.bitCount(i12 >> 30) + iArr[i11 + 4]];
    }

    public final int t(int i10) {
        return z0.a(r(i10), this.f45685b);
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f45701t + " end=" + this.u + " size = " + p() + " gap=" + this.f45690g + '-' + (this.f45690g + this.f45691h) + ')';
    }

    public final boolean u(int i10, int i11) {
        int o3;
        int t9;
        if (i11 == this.f45702v) {
            o3 = this.u;
        } else {
            C0889y c0889y = this.f45697p;
            if (i11 > c0889y.a(0)) {
                t9 = t(i11);
            } else {
                int[] iArr = c0889y.f14898b;
                int min = Math.min(iArr.length, c0889y.f14897a);
                int i12 = 0;
                while (true) {
                    if (i12 >= min) {
                        i12 = -1;
                        break;
                    }
                    if (iArr[i12] == i11) {
                        break;
                    }
                    i12++;
                }
                if (i12 < 0) {
                    t9 = t(i11);
                } else {
                    o3 = (o() - this.f45691h) - this.f45698q.f14898b[i12];
                }
            }
            o3 = t9 + i11;
        }
        return i10 > i11 && i10 < o3;
    }

    public final void v(int i10) {
        if (i10 > 0) {
            int i11 = this.f45701t;
            A(i11);
            int i12 = this.f45690g;
            int i13 = this.f45691h;
            int[] iArr = this.f45685b;
            int length = iArr.length / 5;
            int i14 = length - i13;
            if (i13 < i10) {
                int max = Math.max(Math.max(length * 2, i14 + i10), 32);
                int[] iArr2 = new int[max * 5];
                int i15 = max - i14;
                ArraysKt.v(0, 0, iArr, iArr2, i12 * 5);
                ArraysKt.v((i12 + i15) * 5, (i13 + i12) * 5, iArr, iArr2, length * 5);
                this.f45685b = iArr2;
                i13 = i15;
            }
            int i16 = this.u;
            if (i16 >= i12) {
                this.u = i16 + i10;
            }
            int i17 = i12 + i10;
            this.f45690g = i17;
            this.f45691h = i13 - i10;
            int i18 = i(i14 > 0 ? f(i11 + i10) : 0, this.m >= i12 ? this.f45694k : 0, this.f45695l, this.f45686c.length);
            for (int i19 = i12; i19 < i17; i19++) {
                this.f45685b[(i19 * 5) + 4] = i18;
            }
            int i20 = this.m;
            if (i20 >= i12) {
                this.m = i20 + i10;
            }
        }
    }

    public final void w(int i10, int i11) {
        if (i10 > 0) {
            B(this.f45692i, i11);
            int i12 = this.f45694k;
            int i13 = this.f45695l;
            if (i13 < i10) {
                Object[] objArr = this.f45686c;
                int length = objArr.length;
                int i14 = length - i13;
                int max = Math.max(Math.max(length * 2, i14 + i10), 32);
                Object[] objArr2 = new Object[max];
                for (int i15 = 0; i15 < max; i15++) {
                    objArr2[i15] = null;
                }
                int i16 = max - i14;
                int i17 = i13 + i12;
                System.arraycopy(objArr, 0, objArr2, 0, i12);
                System.arraycopy(objArr, i17, objArr2, i12 + i16, length - i17);
                this.f45686c = objArr2;
                i13 = i16;
            }
            int i18 = this.f45693j;
            if (i18 >= i12) {
                this.f45693j = i18 + i10;
            }
            this.f45694k = i12 + i10;
            this.f45695l = i13 - i10;
        }
    }

    public final boolean x(int i10) {
        return (this.f45685b[(r(i10) * 5) + 1] & 1073741824) != 0;
    }

    public final void z(x0 x0Var, int i10) {
        if (this.n <= 0) {
            AbstractC3508t.c("Check failed");
        }
        if (i10 == 0 && this.f45701t == 0 && this.f45684a.f45980b == 0) {
            int[] iArr = x0Var.f45979a;
            int i11 = iArr[(i10 * 5) + 3];
            int i12 = x0Var.f45980b;
            if (i11 == i12) {
                int[] iArr2 = this.f45685b;
                Object[] objArr = this.f45686c;
                ArrayList arrayList = this.f45687d;
                HashMap hashMap = this.f45688e;
                y.z zVar = this.f45689f;
                Object[] objArr2 = x0Var.f45981c;
                int i13 = x0Var.f45982d;
                HashMap hashMap2 = x0Var.f45988j;
                y.z zVar2 = x0Var.f45989k;
                this.f45685b = iArr;
                this.f45686c = objArr2;
                this.f45687d = x0Var.f45987i;
                this.f45690g = i12;
                this.f45691h = (iArr.length / 5) - i12;
                this.f45694k = i13;
                this.f45695l = objArr2.length - i13;
                this.m = i12;
                this.f45688e = hashMap2;
                this.f45689f = zVar2;
                x0Var.f45979a = iArr2;
                x0Var.f45980b = 0;
                x0Var.f45981c = objArr;
                x0Var.f45982d = 0;
                x0Var.f45987i = arrayList;
                x0Var.f45988j = hashMap;
                x0Var.f45989k = zVar;
                return;
            }
        }
        A0 s6 = x0Var.s();
        try {
            C3474b.n(s6, i10, this, true, true, false);
            s6.e(true);
        } catch (Throwable th2) {
            s6.e(false);
            throw th2;
        }
    }
}
