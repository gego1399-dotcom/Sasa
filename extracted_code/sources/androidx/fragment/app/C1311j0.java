package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;

/* renamed from: androidx.fragment.app.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1311j0 implements InterfaceC1307h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f21511a;

    public C1311j0(k0 k0Var) {
        this.f21511a = k0Var;
    }

    @Override // androidx.fragment.app.InterfaceC1307h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean T7;
        k0 k0Var = this.f21511a;
        ArrayList arrayList5 = k0Var.f21544o;
        if (k0.L(2)) {
            Objects.toString(k0Var.f21532a);
        }
        if (k0Var.f21535d.isEmpty()) {
            T7 = false;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
        } else {
            C1292a c1292a = (C1292a) j0.f.d(1, k0Var.f21535d);
            k0Var.f21539h = c1292a;
            Iterator it = c1292a.f21620c.iterator();
            while (it.hasNext()) {
                I i10 = ((t0) it.next()).f21608b;
                if (i10 != null) {
                    i10.mTransitioning = true;
                }
            }
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
            T7 = k0Var.T(arrayList3, arrayList4, null, -1, 0);
        }
        if (!arrayList5.isEmpty() && arrayList3.size() > 0) {
            ((Boolean) arrayList4.get(arrayList3.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(k0.F((C1292a) it2.next()));
            }
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                if (it3.next() != null) {
                    throw new ClassCastException();
                }
                Iterator it4 = linkedHashSet.iterator();
                if (it4.hasNext()) {
                    throw null;
                }
            }
        }
        return T7;
    }
}
