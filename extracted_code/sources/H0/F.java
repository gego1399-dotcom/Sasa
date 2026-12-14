package h0;

import com.google.firebase.messaging.C2637g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import p0.C4558c;
import r0.AbstractC4681f;
import y.C5247E;

/* loaded from: classes3.dex */
public final class F extends r0.w implements O0 {

    /* renamed from: b, reason: collision with root package name */
    public final Function0 f45720b;

    /* renamed from: c, reason: collision with root package name */
    public final I0 f45721c;

    /* renamed from: d, reason: collision with root package name */
    public E f45722d = new E(r0.n.k().g());

    public F(I0 i02, Function0 function0) {
        this.f45720b = function0;
        this.f45721c = i02;
    }

    public final E e(E e10, AbstractC4681f abstractC4681f, boolean z5, Function0 function0) {
        j0.e c2;
        E e11;
        I0 i02;
        int i10;
        if (e10.c(this, abstractC4681f)) {
            if (z5) {
                c2 = androidx.compose.runtime.d.c();
                Object[] objArr = c2.f49735a;
                int i11 = c2.f49737c;
                for (int i12 = 0; i12 < i11; i12++) {
                    ((r) objArr[i12]).b();
                }
                try {
                    C5247E c5247e = e10.f45715e;
                    C2637g c2637g = J0.f45730a;
                    C4558c c4558c = (C4558c) c2637g.get();
                    if (c4558c == null) {
                        c4558c = new C4558c();
                        c2637g.q(c4558c);
                    }
                    int i13 = c4558c.f53782a;
                    Object[] objArr2 = c5247e.f57848b;
                    int[] iArr = c5247e.f57849c;
                    long[] jArr = c5247e.f57847a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i14 = 0;
                        while (true) {
                            long j10 = jArr[i14];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i15 = 8;
                                int i16 = 8 - ((~(i14 - length)) >>> 31);
                                int i17 = 0;
                                while (i17 < i16) {
                                    if ((j10 & 255) < 128) {
                                        int i18 = (i14 << 3) + i17;
                                        i10 = i15;
                                        r0.v vVar = (r0.v) objArr2[i18];
                                        c4558c.f53782a = i13 + iArr[i18];
                                        Function1 e12 = abstractC4681f.e();
                                        if (e12 != null) {
                                            e12.invoke(vVar);
                                        }
                                    } else {
                                        i10 = i15;
                                    }
                                    j10 >>= i10;
                                    i17++;
                                    i15 = i10;
                                }
                                if (i16 != i15) {
                                    break;
                                }
                            }
                            if (i14 == length) {
                                break;
                            }
                            i14++;
                        }
                    }
                    c4558c.f53782a = i13;
                    Unit unit = Unit.INSTANCE;
                    Object[] objArr3 = c2.f49735a;
                    int i19 = c2.f49737c;
                    for (int i20 = 0; i20 < i19; i20++) {
                        ((r) objArr3[i20]).a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return e10;
        }
        C5247E c5247e2 = new C5247E();
        C2637g c2637g2 = J0.f45730a;
        C4558c c4558c2 = (C4558c) c2637g2.get();
        if (c4558c2 == null) {
            c4558c2 = new C4558c();
            c2637g2.q(c4558c2);
        }
        int i21 = c4558c2.f53782a;
        c2 = androidx.compose.runtime.d.c();
        Object[] objArr4 = c2.f49735a;
        int i22 = c2.f49737c;
        for (int i23 = 0; i23 < i22; i23++) {
            ((r) objArr4[i23]).b();
        }
        try {
            c4558c2.f53782a = i21 + 1;
            Object o3 = C4430a.o(function0, new I.h0(this, c4558c2, c5247e2, i21, 3));
            c4558c2.f53782a = i21;
            Object[] objArr5 = c2.f49735a;
            int i24 = c2.f49737c;
            for (int i25 = 0; i25 < i24; i25++) {
                ((r) objArr5[i25]).a();
            }
            Object obj = r0.n.f54460c;
            synchronized (obj) {
                try {
                    AbstractC4681f k10 = r0.n.k();
                    Object obj2 = e10.f45716f;
                    if (obj2 == E.f45712h || (i02 = this.f45721c) == null || !i02.a(o3, obj2)) {
                        E e13 = this.f45722d;
                        synchronized (obj) {
                            r0.x m = r0.n.m(e13, this);
                            m.a(e13);
                            m.f54497a = k10.g();
                            e11 = (E) m;
                            e11.f45715e = c5247e2;
                            e11.f45717g = e11.d(this, k10);
                            e11.f45716f = o3;
                        }
                        return e11;
                    }
                    e10.f45715e = c5247e2;
                    e10.f45717g = e10.d(this, k10);
                    e11 = e10;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            C4558c c4558c3 = (C4558c) J0.f45730a.get();
            if (c4558c3 == null || c4558c3.f53782a != 0) {
                return e11;
            }
            r0.n.k().m();
            synchronized (obj) {
                AbstractC4681f k11 = r0.n.k();
                e11.f45713c = k11.g();
                e11.f45714d = k11.h();
                Unit unit2 = Unit.INSTANCE;
                return e11;
            }
        } finally {
            Object[] objArr6 = c2.f49735a;
            int i26 = c2.f49737c;
            for (int i27 = 0; i27 < i26; i27++) {
                ((r) objArr6[i27]).a();
            }
        }
    }

    public final E g() {
        AbstractC4681f k10 = r0.n.k();
        return e((E) r0.n.j(this.f45722d, k10), k10, false, this.f45720b);
    }

    @Override // h0.O0
    public final Object getValue() {
        Function1 e10 = r0.n.k().e();
        if (e10 != null) {
            e10.invoke(this);
        }
        AbstractC4681f k10 = r0.n.k();
        return e((E) r0.n.j(this.f45722d, k10), k10, true, this.f45720b).f45716f;
    }

    @Override // r0.v
    public final r0.x n() {
        return this.f45722d;
    }

    @Override // r0.v
    public final void r(r0.x xVar) {
        Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f45722d = (E) xVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DerivedState(value=");
        E e10 = (E) r0.n.i(this.f45722d);
        sb2.append(e10.c(this, r0.n.k()) ? String.valueOf(e10.f45716f) : "<Not calculated>");
        sb2.append(")@");
        sb2.append(hashCode());
        return sb2.toString();
    }
}
