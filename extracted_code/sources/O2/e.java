package O2;

import C2.InterfaceC0214g;
import C2.P;
import O4.C0650q;
import c3.C1550C;
import c3.C1552E;
import c3.C1553F;
import c3.C1554G;
import c3.C1555H;
import c3.C1575t;
import c3.C1580y;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f11046a;

    /* renamed from: b, reason: collision with root package name */
    public final C1550C f11047b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f11048c;

    public /* synthetic */ e(CopyOnWriteArrayList copyOnWriteArrayList, int i10, C1550C c1550c) {
        this.f11048c = copyOnWriteArrayList;
        this.f11046a = i10;
        this.f11047b = c1550c;
    }

    public void a(InterfaceC0214g interfaceC0214g) {
        Iterator it = this.f11048c.iterator();
        while (it.hasNext()) {
            C1555H c1555h = (C1555H) it.next();
            P.V(c1555h.f23273a, new A2.j(20, interfaceC0214g, c1555h.f23274b));
        }
    }

    public void b(int i10, androidx.media3.common.b bVar, int i11, Object obj, long j10) {
        a(new Ag.b(19, this, new C1580y(1, i10, bVar, i11, obj, P.e0(j10), -9223372036854775807L)));
    }

    public void c(C1575t c1575t, int i10, int i11, androidx.media3.common.b bVar, int i12, Object obj, long j10, long j11) {
        a(new C1553F(this, c1575t, new C1580y(i10, i11, bVar, i12, obj, P.e0(j10), P.e0(j11)), 1));
    }

    public void d(C1575t c1575t, int i10) {
        e(c1575t, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public void e(C1575t c1575t, int i10, int i11, androidx.media3.common.b bVar, int i12, Object obj, long j10, long j11) {
        a(new C1553F(this, c1575t, new C1580y(i10, i11, bVar, i12, obj, P.e0(j10), P.e0(j11)), 0));
    }

    public void f(C1575t c1575t, int i10, int i11, androidx.media3.common.b bVar, int i12, Object obj, long j10, long j11, IOException iOException, boolean z5) {
        a(new C1554G(this, c1575t, new C1580y(i10, i11, bVar, i12, obj, P.e0(j10), P.e0(j11)), iOException, z5));
    }

    public void g(C1575t c1575t, int i10, IOException iOException, boolean z5) {
        f(c1575t, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z5);
    }

    public void h(C1575t c1575t, int i10, int i11, androidx.media3.common.b bVar, int i12, Object obj, long j10, long j11, int i13) {
        a(new C1552E(this, c1575t, new C1580y(i10, i11, bVar, i12, obj, P.e0(j10), P.e0(j11)), i13));
    }

    public void i(int i10, long j10, long j11) {
        C1580y c1580y = new C1580y(1, i10, null, 3, null, P.e0(j10), P.e0(j11));
        C1550C c1550c = this.f11047b;
        c1550c.getClass();
        a(new C0650q(this, c1550c, c1580y, 1));
    }
}
