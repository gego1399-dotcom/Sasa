package androidx.compose.foundation.lazy.layout;

import A.B;
import K.l;
import K.o;
import L.C0569l;
import L.C0570m;
import Q0.b0;
import S0.AbstractC0863d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import t0.InterfaceC4837r;
import y.C5252J;
import y.C5253K;
import y.S;
import y.T;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final C5252J f20756a;

    /* renamed from: b, reason: collision with root package name */
    public e f20757b;

    /* renamed from: c, reason: collision with root package name */
    public final C5253K f20758c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f20759d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f20760e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f20761f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f20762g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f20763h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC4837r f20764i;

    public c() {
        long[] jArr = S.f57898a;
        this.f20756a = new C5252J();
        C5253K c5253k = T.f57899a;
        this.f20758c = new C5253K();
        this.f20759d = new ArrayList();
        this.f20760e = new ArrayList();
        this.f20761f = new ArrayList();
        this.f20762g = new ArrayList();
        this.f20763h = new ArrayList();
        this.f20764i = new AbstractC0863d0(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement

            /* renamed from: a, reason: collision with root package name */
            public final c f20750a;

            {
                this.f20750a = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && Intrinsics.areEqual(this.f20750a, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).f20750a);
            }

            @Override // S0.AbstractC0863d0
            public final AbstractC4836q h() {
                C0569l c0569l = new C0569l();
                c0569l.f9476o = this.f20750a;
                return c0569l;
            }

            public final int hashCode() {
                return this.f20750a.hashCode();
            }

            @Override // S0.AbstractC0863d0
            public final void i(AbstractC4836q abstractC4836q) {
                C0569l c0569l = (C0569l) abstractC4836q;
                c cVar = c0569l.f9476o;
                c cVar2 = this.f20750a;
                if (Intrinsics.areEqual(cVar, cVar2) || !c0569l.f54998a.n) {
                    return;
                }
                c cVar3 = c0569l.f9476o;
                cVar3.c();
                cVar3.f20757b = null;
                c0569l.f9476o = cVar2;
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.f20750a + ')';
            }
        };
    }

    public static int d(int[] iArr, o oVar) {
        oVar.getClass();
        int i10 = iArr[0] + oVar.n;
        iArr[0] = i10;
        return Math.max(0, i10);
    }

    public final long a() {
        ArrayList arrayList = this.f20763h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        B.u(arrayList.get(0));
        throw null;
    }

    public final void b(int i10, int i11, ArrayList arrayList, e eVar, l lVar, boolean z5, boolean z6, int i12, int i13) {
        Throwable th2;
        ArrayList arrayList2;
        int i14;
        int i15;
        e eVar2 = this.f20757b;
        this.f20757b = eVar;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            o oVar = (o) arrayList.get(i16);
            int size2 = oVar.f8725b.size();
            for (int i17 = 0; i17 < size2; i17++) {
                ((b0) oVar.f8725b.get(i17)).j();
            }
        }
        C5252J c5252j = this.f20756a;
        if (c5252j.i()) {
            c();
            return;
        }
        boolean z10 = z5 || !z6;
        Object[] objArr = c5252j.f57871b;
        long[] jArr = c5252j.f57870a;
        int i18 = 2;
        int length = jArr.length - 2;
        C5253K c5253k = this.f20758c;
        if (length >= 0) {
            int i19 = 0;
            while (true) {
                long j10 = jArr[i19];
                int i20 = i19;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i21 = 8 - ((~(i20 - length)) >>> 31);
                    long j11 = j10;
                    for (int i22 = 0; i22 < i21; i22++) {
                        if ((j11 & 255) < 128) {
                            c5253k.a(objArr[(i20 << 3) + i22]);
                        }
                        j11 >>= 8;
                    }
                    if (i21 != 8) {
                        break;
                    }
                }
                if (i20 == length) {
                    break;
                } else {
                    i19 = i20 + 1;
                }
            }
        }
        int size3 = arrayList.size();
        for (int i23 = 0; i23 < size3; i23++) {
            o oVar2 = (o) arrayList.get(i23);
            c5253k.l(oVar2.f8732i);
            int size4 = oVar2.f8725b.size();
            for (int i24 = 0; i24 < size4; i24++) {
                ((b0) oVar2.f8725b.get(i24)).j();
            }
            B.u(c5252j.k(oVar2.f8732i));
            Unit unit = Unit.INSTANCE;
        }
        int[] iArr = new int[1];
        Throwable th3 = null;
        ArrayList arrayList3 = this.f20760e;
        ArrayList arrayList4 = this.f20759d;
        if (z10 && eVar2 != null) {
            if (arrayList4.isEmpty()) {
                i15 = 0;
            } else {
                if (arrayList4.size() > 1) {
                    p.n(new C0570m(eVar2, i18), arrayList4);
                }
                if (arrayList4.size() > 0) {
                    o oVar3 = (o) arrayList4.get(0);
                    d(iArr, oVar3);
                    Object g8 = c5252j.g(oVar3.f8732i);
                    Intrinsics.checkNotNull(g8);
                    B.u(g8);
                    oVar3.a(0);
                    throw null;
                }
                i15 = 0;
                Arrays.fill(iArr, 0, 1, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    p.n(new C0570m(eVar2, i15), arrayList3);
                }
                if (arrayList3.size() > 0) {
                    o oVar4 = (o) arrayList3.get(i15);
                    d(iArr, oVar4);
                    Object g9 = c5252j.g(oVar4.f8732i);
                    Intrinsics.checkNotNull(g9);
                    B.u(g9);
                    oVar4.a(i15);
                    throw null;
                }
                Arrays.fill(iArr, i15, 1, i15);
            }
        }
        Object[] objArr2 = c5253k.f57877b;
        long[] jArr2 = c5253k.f57876a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i25 = 0;
            while (true) {
                long j12 = jArr2[i25];
                th2 = th3;
                arrayList2 = arrayList3;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i26 = 8 - ((~(i25 - length2)) >>> 31);
                    for (int i27 = 0; i27 < i26; i27++) {
                        if ((j12 & 255) < 128) {
                            B.u(c5252j.g(objArr2[(i25 << 3) + i27]));
                        }
                        j12 >>= 8;
                    }
                    if (i26 != 8) {
                        break;
                    }
                }
                if (i25 == length2) {
                    break;
                }
                i25++;
                th3 = th2;
                arrayList3 = arrayList2;
            }
        } else {
            th2 = null;
            arrayList2 = arrayList3;
        }
        ArrayList arrayList5 = this.f20761f;
        if (arrayList5.isEmpty()) {
            i14 = 1;
        } else {
            if (arrayList5.size() > 1) {
                p.n(new C0570m(eVar, 3), arrayList5);
            }
            if (arrayList5.size() > 0) {
                o oVar5 = (o) arrayList5.get(0);
                Object g10 = c5252j.g(oVar5.f8732i);
                Intrinsics.checkNotNull(g10);
                B.u(g10);
                d(iArr, oVar5);
                if (!z5) {
                    throw th2;
                }
                ((o) CollectionsKt.J(arrayList)).a(0);
                throw th2;
            }
            i14 = 1;
            Arrays.fill(iArr, 0, 1, 0);
        }
        ArrayList arrayList6 = this.f20762g;
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > i14) {
                p.n(new C0570m(eVar, i14), arrayList6);
            }
            if (arrayList6.size() > 0) {
                o oVar6 = (o) arrayList6.get(0);
                Object g11 = c5252j.g(oVar6.f8732i);
                Intrinsics.checkNotNull(g11);
                B.u(g11);
                d(iArr, oVar6);
                if (!z5) {
                    throw th2;
                }
                o oVar7 = (o) CollectionsKt.V(arrayList);
                oVar7.a(0);
                int i28 = oVar7.n;
                throw th2;
            }
        }
        Collections.reverse(arrayList5);
        Unit unit2 = Unit.INSTANCE;
        arrayList.addAll(0, arrayList5);
        arrayList.addAll(arrayList6);
        arrayList4.clear();
        arrayList2.clear();
        arrayList5.clear();
        arrayList6.clear();
        c5253k.b();
    }

    public final void c() {
        C5252J c5252j = this.f20756a;
        if (c5252j.j()) {
            Object[] objArr = c5252j.f57872c;
            long[] jArr = c5252j.f57870a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                B.u(objArr[(i10 << 3) + i12]);
                                throw null;
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                    }
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            c5252j.a();
        }
    }
}
