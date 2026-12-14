package B;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class I0 {

    /* renamed from: a, reason: collision with root package name */
    public final O0 f1015a;

    /* renamed from: b, reason: collision with root package name */
    public final I0 f1016b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1017c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3475b0 f1018d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3475b0 f1019e;

    /* renamed from: f, reason: collision with root package name */
    public final h0.E0 f1020f = androidx.compose.runtime.d.h(0);

    /* renamed from: g, reason: collision with root package name */
    public final h0.E0 f1021g = androidx.compose.runtime.d.h(Long.MIN_VALUE);

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC3475b0 f1022h;

    /* renamed from: i, reason: collision with root package name */
    public final SnapshotStateList f1023i;

    /* renamed from: j, reason: collision with root package name */
    public final SnapshotStateList f1024j;

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC3475b0 f1025k;

    /* renamed from: l, reason: collision with root package name */
    public final h0.F f1026l;

    public I0(O0 o02, I0 i02, String str) {
        this.f1015a = o02;
        this.f1016b = i02;
        this.f1017c = str;
        this.f1018d = androidx.compose.runtime.d.j(o02.C2());
        this.f1019e = androidx.compose.runtime.d.j(new D0(o02.C2(), o02.C2()));
        Boolean bool = Boolean.FALSE;
        this.f1022h = androidx.compose.runtime.d.j(bool);
        this.f1023i = new SnapshotStateList();
        this.f1024j = new SnapshotStateList();
        this.f1025k = androidx.compose.runtime.d.j(bool);
        this.f1026l = androidx.compose.runtime.d.e(new C0172y0(this, 1));
        o02.H2(this);
    }

    public final void a(Object obj, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1493585151);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(obj) : c3507s.h(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(this) ? 32 : 16;
        }
        if (!c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            c3507s.Q();
        } else if (h()) {
            c3507s.W(467781377);
            c3507s.p(false);
        } else {
            c3507s.W(466120769);
            q(obj);
            int i12 = i11 & 112;
            boolean z5 = i12 == 32;
            Object K5 = c3507s.K();
            h0.W w6 = C3498n.f45850a;
            if (z5 || K5 == w6) {
                K5 = androidx.compose.runtime.d.e(new C0172y0(this, 0));
                c3507s.g0(K5);
            }
            if (((Boolean) ((h0.O0) K5).getValue()).booleanValue()) {
                c3507s.W(466528884);
                Object K9 = c3507s.K();
                if (K9 == w6) {
                    K9 = C3474b.k(c3507s);
                    c3507s.g0(K9);
                }
                dl.G g8 = (dl.G) K9;
                boolean h6 = c3507s.h(g8) | (i12 == 32);
                Object K10 = c3507s.K();
                if (h6 || K10 == w6) {
                    K10 = new M(1, g8, this);
                    c3507s.g0(K10);
                }
                C3474b.c(g8, this, (Function1) K10, c3507s);
                c3507s.p(false);
            } else {
                c3507s.W(467771457);
                c3507s.p(false);
            }
            c3507s.p(false);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(this, obj, i10, 0);
        }
    }

    public final long b() {
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            h0.E0 e02 = ((E0) snapshotStateList.get(i10)).f989l;
            j10 = Math.max(j10, ((h0.F0) r0.n.t((h0.F0) e02.f45719c, e02)).f45723c);
        }
        SnapshotStateList snapshotStateList2 = this.f1024j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            j10 = Math.max(j10, ((I0) snapshotStateList2.get(i11)).b());
        }
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            E0 e02 = (E0) snapshotStateList.get(i10);
            e02.f983f = null;
            e02.f982e = null;
            e02.f986i = false;
        }
        SnapshotStateList snapshotStateList2 = this.f1024j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((I0) snapshotStateList2.get(i11)).c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d() {
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((E0) snapshotStateList.get(i10)).f982e != null) {
                return true;
            }
        }
        SnapshotStateList snapshotStateList2 = this.f1024j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (((I0) snapshotStateList2.get(i11)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        I0 i02 = this.f1016b;
        if (i02 != null) {
            return i02.e();
        }
        h0.E0 e02 = this.f1020f;
        return ((h0.F0) r0.n.t((h0.F0) e02.f45719c, e02)).f45723c;
    }

    public final C0 f() {
        return (C0) ((h0.H0) this.f1019e).getValue();
    }

    public final Object g() {
        return ((h0.H0) this.f1018d).getValue();
    }

    public final boolean h() {
        return ((Boolean) ((h0.H0) this.f1025k).getValue()).booleanValue();
    }

    public final void i(long j10, boolean z5) {
        h0.E0 e02 = this.f1021g;
        long j11 = ((h0.F0) r0.n.t((h0.F0) e02.f45719c, e02)).f45723c;
        O0 o02 = this.f1015a;
        if (j11 == Long.MIN_VALUE) {
            e02.h(j10);
            ((h0.H0) ((InterfaceC3475b0) o02.f1059a)).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((h0.H0) ((InterfaceC3475b0) o02.f1059a)).getValue()).booleanValue()) {
            ((h0.H0) ((InterfaceC3475b0) o02.f1059a)).setValue(Boolean.TRUE);
        }
        ((h0.H0) this.f1022h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        boolean z6 = true;
        for (int i10 = 0; i10 < size; i10++) {
            E0 e03 = (E0) snapshotStateList.get(i10);
            InterfaceC3475b0 interfaceC3475b0 = e03.f984g;
            InterfaceC3475b0 interfaceC3475b02 = e03.f984g;
            if (!((Boolean) ((h0.H0) interfaceC3475b0).getValue()).booleanValue()) {
                long d7 = z5 ? e03.c().d() : j10;
                e03.g(e03.c().f(d7));
                e03.f988k = e03.c().b(d7);
                if (e03.c().c(d7)) {
                    ((h0.H0) interfaceC3475b02).setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) ((h0.H0) interfaceC3475b02).getValue()).booleanValue()) {
                z6 = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this.f1024j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            I0 i02 = (I0) snapshotStateList2.get(i11);
            InterfaceC3475b0 interfaceC3475b03 = i02.f1018d;
            O0 o03 = i02.f1015a;
            if (!Intrinsics.areEqual(((h0.H0) interfaceC3475b03).getValue(), o03.C2())) {
                i02.i(j10, z5);
            }
            if (!Intrinsics.areEqual(((h0.H0) i02.f1018d).getValue(), o03.C2())) {
                z6 = false;
            }
        }
        if (z6) {
            j();
        }
    }

    public final void j() {
        this.f1021g.h(Long.MIN_VALUE);
        O0 o02 = this.f1015a;
        if (o02 instanceof S) {
            ((S) o02).G2(((h0.H0) this.f1018d).getValue());
        }
        o(0L);
        ((h0.H0) ((InterfaceC3475b0) o02.f1059a)).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.f1024j;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((I0) snapshotStateList.get(i10)).j();
        }
    }

    public final void k(float f6) {
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            E0 e02 = (E0) snapshotStateList.get(i10);
            e02.getClass();
            if (f6 == -4.0f || f6 == -5.0f) {
                C0170x0 c0170x0 = e02.f983f;
                if (c0170x0 != null) {
                    e02.c().h(c0170x0.f1310c);
                    e02.f982e = null;
                    e02.f983f = null;
                }
                Object obj = f6 == -4.0f ? e02.c().f1311d : e02.c().f1310c;
                e02.c().h(obj);
                e02.c().i(obj);
                e02.g(obj);
                e02.f989l.h(e02.c().d());
            } else {
                e02.f985h.g(f6);
            }
        }
        SnapshotStateList snapshotStateList2 = this.f1024j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((I0) snapshotStateList2.get(i11)).k(f6);
        }
    }

    public final void l(Object obj, Object obj2) {
        this.f1021g.h(Long.MIN_VALUE);
        O0 o02 = this.f1015a;
        ((h0.H0) ((InterfaceC3475b0) o02.f1059a)).setValue(Boolean.FALSE);
        boolean h6 = h();
        InterfaceC3475b0 interfaceC3475b0 = this.f1018d;
        if (!h6 || !Intrinsics.areEqual(o02.C2(), obj) || !Intrinsics.areEqual(((h0.H0) interfaceC3475b0).getValue(), obj2)) {
            if (!Intrinsics.areEqual(o02.C2(), obj) && (o02 instanceof S)) {
                ((S) o02).G2(obj);
            }
            ((h0.H0) interfaceC3475b0).setValue(obj2);
            ((h0.H0) this.f1025k).setValue(Boolean.TRUE);
            ((h0.H0) this.f1019e).setValue(new D0(obj, obj2));
        }
        SnapshotStateList snapshotStateList = this.f1024j;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            I0 i02 = (I0) snapshotStateList.get(i10);
            Intrinsics.b(i02, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (i02.h()) {
                i02.l(i02.f1015a.C2(), ((h0.H0) i02.f1018d).getValue());
            }
        }
        SnapshotStateList snapshotStateList2 = this.f1023i;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((E0) snapshotStateList2.get(i11)).f(0L);
        }
    }

    public final void m(long j10) {
        h0.E0 e02 = this.f1021g;
        if (((h0.F0) r0.n.t((h0.F0) e02.f45719c, e02)).f45723c == Long.MIN_VALUE) {
            e02.h(j10);
        }
        o(j10);
        ((h0.H0) this.f1022h).setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((E0) snapshotStateList.get(i10)).f(j10);
        }
        SnapshotStateList snapshotStateList2 = this.f1024j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            I0 i02 = (I0) snapshotStateList2.get(i11);
            if (!Intrinsics.areEqual(((h0.H0) i02.f1018d).getValue(), i02.f1015a.C2())) {
                i02.m(j10);
            }
        }
    }

    public final void n(C0125a0 c0125a0) {
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            E0 e02 = (E0) snapshotStateList.get(i10);
            InterfaceC3475b0 interfaceC3475b0 = e02.f987j;
            if (!Intrinsics.areEqual(e02.c().f1310c, e02.c().f1311d)) {
                e02.f983f = e02.c();
                e02.f982e = c0125a0;
            }
            h0.H0 h02 = (h0.H0) interfaceC3475b0;
            ((h0.H0) e02.f981d).setValue(new C0170x0(e02.n, e02.f978a, h02.getValue(), h02.getValue(), e02.f988k.c()));
            e02.f989l.h(e02.c().d());
            e02.f986i = true;
        }
        SnapshotStateList snapshotStateList2 = this.f1024j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((I0) snapshotStateList2.get(i11)).n(c0125a0);
        }
    }

    public final void o(long j10) {
        if (this.f1016b == null) {
            this.f1020f.h(j10);
        }
    }

    public final void p() {
        C0170x0 c0170x0;
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            E0 e02 = (E0) snapshotStateList.get(i10);
            C0125a0 c0125a0 = e02.f982e;
            if (c0125a0 != null && (c0170x0 = e02.f983f) != null) {
                long S6 = Mj.a.S(c0125a0.f1115g * c0125a0.f1112d);
                Object f6 = c0170x0.f(S6);
                if (e02.f986i) {
                    e02.c().i(f6);
                }
                e02.c().h(f6);
                e02.f989l.h(e02.c().d());
                if (e02.e() == -2.0f || e02.f986i) {
                    e02.g(f6);
                } else {
                    e02.f(e02.f990o.e());
                }
                if (S6 >= c0125a0.f1115g) {
                    e02.f982e = null;
                    e02.f983f = null;
                } else {
                    c0125a0.f1111c = false;
                }
            }
        }
        SnapshotStateList snapshotStateList2 = this.f1024j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((I0) snapshotStateList2.get(i11)).p();
        }
    }

    public final void q(Object obj) {
        InterfaceC3475b0 interfaceC3475b0 = this.f1018d;
        h0.H0 h02 = (h0.H0) interfaceC3475b0;
        if (Intrinsics.areEqual(h02.getValue(), obj)) {
            return;
        }
        ((h0.H0) this.f1019e).setValue(new D0(h02.getValue(), obj));
        O0 o02 = this.f1015a;
        if (!Intrinsics.areEqual(o02.C2(), h02.getValue())) {
            o02.G2(h02.getValue());
        }
        ((h0.H0) interfaceC3475b0).setValue(obj);
        h0.E0 e02 = this.f1021g;
        if (((h0.F0) r0.n.t((h0.F0) e02.f45719c, e02)).f45723c == Long.MIN_VALUE) {
            ((h0.H0) this.f1022h).setValue(Boolean.TRUE);
        }
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((E0) snapshotStateList.get(i10)).f985h.g(-2.0f);
        }
    }

    public final String toString() {
        SnapshotStateList snapshotStateList = this.f1023i;
        int size = snapshotStateList.size();
        String str = "Transition animation values: ";
        for (int i10 = 0; i10 < size; i10++) {
            str = str + ((E0) snapshotStateList.get(i10)) + ", ";
        }
        return str;
    }
}
