package androidx.fragment.app;

import e.C3080a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Z extends e.y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f21474b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(k0 k0Var) {
        super(false);
        this.f21474b = k0Var;
    }

    @Override // e.y
    public final void handleOnBackCancelled() {
        boolean L10 = k0.L(3);
        k0 k0Var = this.f21474b;
        if (L10) {
            Objects.toString(k0Var);
        }
        if (k0.L(3)) {
            Objects.toString(k0Var.f21539h);
        }
        C1292a c1292a = k0Var.f21539h;
        if (c1292a != null) {
            c1292a.u = false;
            c1292a.g();
            C1292a c1292a2 = k0Var.f21539h;
            Ye.p pVar = new Ye.p(5, k0Var);
            if (c1292a2.f21634s == null) {
                c1292a2.f21634s = new ArrayList();
            }
            c1292a2.f21634s.add(pVar);
            k0Var.f21539h.h();
            k0Var.f21540i = true;
            k0Var.z(true);
            k0Var.E();
            k0Var.f21540i = false;
            k0Var.f21539h = null;
        }
    }

    @Override // e.y
    public final void handleOnBackPressed() {
        boolean L10 = k0.L(3);
        k0 k0Var = this.f21474b;
        if (L10) {
            Objects.toString(k0Var);
        }
        Z z5 = k0Var.f21541j;
        ArrayList arrayList = k0Var.f21544o;
        k0Var.f21540i = true;
        k0Var.z(true);
        k0Var.f21540i = false;
        if (k0Var.f21539h == null) {
            if (z5.isEnabled()) {
                k0.L(3);
                k0Var.R();
                return;
            } else {
                k0.L(3);
                k0Var.f21538g.b().a();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(k0.F(k0Var.f21539h));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                A.B.u(it.next());
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
            }
        }
        Iterator it3 = k0Var.f21539h.f21620c.iterator();
        while (it3.hasNext()) {
            I i10 = ((t0) it3.next()).f21608b;
            if (i10 != null) {
                i10.mTransitioning = false;
            }
        }
        Iterator it4 = k0Var.f(new ArrayList(Collections.singletonList(k0Var.f21539h)), 0, 1).iterator();
        while (it4.hasNext()) {
            C1317p c1317p = (C1317p) it4.next();
            c1317p.getClass();
            k0.L(3);
            ArrayList arrayList2 = c1317p.f21588c;
            c1317p.m(arrayList2);
            c1317p.c(arrayList2);
        }
        Iterator it5 = k0Var.f21539h.f21620c.iterator();
        while (it5.hasNext()) {
            I i11 = ((t0) it5.next()).f21608b;
            if (i11 != null && i11.mContainer == null) {
                k0Var.g(i11).i();
            }
        }
        k0Var.f21539h = null;
        k0Var.h0();
        if (k0.L(3)) {
            z5.isEnabled();
            k0Var.toString();
        }
    }

    @Override // e.y
    public final void handleOnBackProgressed(C3080a backEvent) {
        boolean L10 = k0.L(2);
        k0 k0Var = this.f21474b;
        if (L10) {
            Objects.toString(k0Var);
        }
        if (k0Var.f21539h != null) {
            Iterator it = k0Var.f(new ArrayList(Collections.singletonList(k0Var.f21539h)), 0, 1).iterator();
            while (it.hasNext()) {
                C1317p c1317p = (C1317p) it.next();
                c1317p.getClass();
                Intrinsics.d(backEvent, "backEvent");
                k0.L(2);
                ArrayList arrayList = c1317p.f21588c;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((H0) it2.next()).f21445k);
                }
                List G02 = CollectionsKt.G0(CollectionsKt.K0(arrayList2));
                int size = G02.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((G0) G02.get(i10)).e(backEvent, c1317p.f21586a);
                }
            }
            Iterator it3 = k0Var.f21544o.iterator();
            if (it3.hasNext()) {
                A.B.u(it3.next());
                throw null;
            }
        }
    }

    @Override // e.y
    public final void handleOnBackStarted(C3080a c3080a) {
        boolean L10 = k0.L(3);
        k0 k0Var = this.f21474b;
        if (L10) {
            Objects.toString(k0Var);
        }
        k0Var.w();
        k0Var.x(new C1311j0(k0Var), false);
    }
}
