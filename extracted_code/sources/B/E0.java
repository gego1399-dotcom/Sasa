package B;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.InterfaceC3475b0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class E0 implements h0.O0 {

    /* renamed from: a, reason: collision with root package name */
    public final Q0 f978a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f979b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3475b0 f980c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3475b0 f981d;

    /* renamed from: e, reason: collision with root package name */
    public C0125a0 f982e;

    /* renamed from: f, reason: collision with root package name */
    public C0170x0 f983f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC3475b0 f984g;

    /* renamed from: h, reason: collision with root package name */
    public final h0.C0 f985h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f986i;

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC3475b0 f987j;

    /* renamed from: k, reason: collision with root package name */
    public AbstractC0159s f988k;

    /* renamed from: l, reason: collision with root package name */
    public final h0.E0 f989l;
    public boolean m;
    public final C0149m0 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ I0 f990o;

    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object, java.util.Map] */
    public E0(I0 i02, Object obj, AbstractC0159s abstractC0159s, Q0 q02) {
        this.f990o = i02;
        this.f978a = q02;
        InterfaceC3475b0 j10 = androidx.compose.runtime.d.j(obj);
        this.f979b = j10;
        Object obj2 = null;
        this.f980c = androidx.compose.runtime.d.j(AbstractC0130d.i(BitmapDescriptorFactory.HUE_RED, null, 7));
        this.f981d = androidx.compose.runtime.d.j(new C0170x0(d(), q02, obj, ((h0.H0) j10).getValue(), abstractC0159s));
        this.f984g = androidx.compose.runtime.d.j(Boolean.TRUE);
        this.f985h = androidx.compose.runtime.d.f(-1.0f);
        this.f987j = androidx.compose.runtime.d.j(obj);
        this.f988k = abstractC0159s;
        this.f989l = androidx.compose.runtime.d.h(c().d());
        Float f6 = (Float) b1.f1131a.get(q02);
        if (f6 != null) {
            float floatValue = f6.floatValue();
            AbstractC0159s abstractC0159s2 = (AbstractC0159s) q02.f1066a.invoke(obj);
            int b7 = abstractC0159s2.b();
            for (int i10 = 0; i10 < b7; i10++) {
                abstractC0159s2.e(floatValue, i10);
            }
            obj2 = this.f978a.f1067b.invoke(abstractC0159s2);
        }
        this.n = AbstractC0130d.i(BitmapDescriptorFactory.HUE_RED, obj2, 3);
    }

    public final C0170x0 c() {
        return (C0170x0) ((h0.H0) this.f981d).getValue();
    }

    public final A d() {
        return (A) ((h0.H0) this.f980c).getValue();
    }

    public final float e() {
        return this.f985h.e();
    }

    public final void f(long j10) {
        if (e() == -1.0f) {
            this.m = true;
            if (Intrinsics.areEqual(c().f1310c, c().f1311d)) {
                g(c().f1310c);
            } else {
                g(c().f(j10));
                this.f988k = c().b(j10);
            }
        }
    }

    public final void g(Object obj) {
        this.f987j.setValue(obj);
    }

    @Override // h0.O0
    public final Object getValue() {
        return ((h0.H0) this.f987j).getValue();
    }

    public final void h(Object obj, boolean z5) {
        C0170x0 c0170x0 = this.f983f;
        Object obj2 = c0170x0 != null ? c0170x0.f1310c : null;
        h0.H0 h02 = (h0.H0) this.f979b;
        boolean areEqual = Intrinsics.areEqual(obj2, h02.getValue());
        h0.E0 e02 = this.f989l;
        InterfaceC3475b0 interfaceC3475b0 = this.f981d;
        if (areEqual) {
            ((h0.H0) interfaceC3475b0).setValue(new C0170x0(this.n, this.f978a, obj, obj, this.f988k.c()));
            this.f986i = true;
            e02.h(c().d());
            return;
        }
        A d7 = (!z5 || this.m) ? d() : d() instanceof C0149m0 ? d() : this.n;
        I0 i02 = this.f990o;
        long e10 = i02.e();
        InterfaceC3475b0 interfaceC3475b02 = i02.f1022h;
        ((h0.H0) interfaceC3475b0).setValue(new C0170x0(e10 <= 0 ? d7 : new C0151n0(d7, i02.e()), this.f978a, obj, h02.getValue(), this.f988k));
        e02.h(c().d());
        this.f986i = false;
        ((h0.H0) interfaceC3475b02).setValue(Boolean.TRUE);
        if (i02.h()) {
            SnapshotStateList snapshotStateList = i02.f1023i;
            int size = snapshotStateList.size();
            long j10 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                E0 e03 = (E0) snapshotStateList.get(i10);
                h0.E0 e04 = e03.f989l;
                j10 = Math.max(j10, ((h0.F0) r0.n.t((h0.F0) e04.f45719c, e04)).f45723c);
                e03.f(0L);
            }
            ((h0.H0) interfaceC3475b02).setValue(Boolean.FALSE);
        }
    }

    public final void i(Object obj, Object obj2, A a2) {
        ((h0.H0) this.f979b).setValue(obj2);
        ((h0.H0) this.f980c).setValue(a2);
        if (Intrinsics.areEqual(c().f1311d, obj) && Intrinsics.areEqual(c().f1310c, obj2)) {
            return;
        }
        h(obj, false);
    }

    public final void j(Object obj, A a2) {
        if (this.f986i) {
            C0170x0 c0170x0 = this.f983f;
            if (Intrinsics.areEqual(obj, c0170x0 != null ? c0170x0.f1310c : null)) {
                return;
            }
        }
        InterfaceC3475b0 interfaceC3475b0 = this.f979b;
        if (Intrinsics.areEqual(((h0.H0) interfaceC3475b0).getValue(), obj) && e() == -1.0f) {
            return;
        }
        ((h0.H0) interfaceC3475b0).setValue(obj);
        ((h0.H0) this.f980c).setValue(a2);
        Object value = e() == -3.0f ? obj : ((h0.H0) this.f987j).getValue();
        InterfaceC3475b0 interfaceC3475b02 = this.f984g;
        h(value, !((Boolean) ((h0.H0) interfaceC3475b02).getValue()).booleanValue());
        ((h0.H0) interfaceC3475b02).setValue(Boolean.valueOf(e() == -3.0f));
        if (e() >= BitmapDescriptorFactory.HUE_RED) {
            g(c().f((long) (e() * c().d())));
        } else if (e() == -3.0f) {
            g(obj);
        }
        this.f986i = false;
        this.f985h.g(-1.0f);
    }

    public final String toString() {
        return "current value: " + ((h0.H0) this.f987j).getValue() + ", target: " + ((h0.H0) this.f979b).getValue() + ", spec: " + d();
    }
}
