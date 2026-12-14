package Rk;

import Qk.AbstractC0722c;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.C0743y;
import Qk.F;
import Qk.Q;
import Qk.U;
import Qk.e0;
import ak.InterfaceC1173Q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f14587a = new e();

    /* JADX WARN: Multi-variable type inference failed */
    public static F b(F f6) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        AbstractC0744z b7;
        Q x10 = f6.x();
        InterfaceC1173Q interfaceC1173Q = null;
        if (x10 instanceof Dk.c) {
            Dk.c cVar = (Dk.c) x10;
            U u = cVar.f3575a;
            U u6 = u.a() == 2 ? u : null;
            e0 A9 = (u6 == null || (b7 = u6.b()) == null) ? null : b7.A();
            if (cVar.f3576b == null) {
                Collection k10 = cVar.k();
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(k10, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault2);
                Iterator it = k10.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC0744z) it.next()).A());
                }
                cVar.f3576b = new i(u, new Ok.d(1, arrayList), interfaceC1173Q, 8);
            }
            i iVar = cVar.f3576b;
            Intrinsics.checkNotNull(iVar);
            return new h(1, iVar, A9, f6.w(), f6.y(), 32);
        }
        if (!(x10 instanceof C0743y) || !f6.y()) {
            return f6;
        }
        C0743y c0743y = (C0743y) x10;
        LinkedHashSet linkedHashSet = c0743y.f13063b;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = linkedHashSet.iterator();
        boolean z5 = false;
        while (it2.hasNext()) {
            arrayList2.add(Ol.l.S((AbstractC0744z) it2.next()));
            z5 = true;
        }
        if (z5) {
            AbstractC0744z abstractC0744z = c0743y.f13062a;
            e0 S6 = abstractC0744z != null ? Ol.l.S(abstractC0744z) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            C0743y c0743y2 = new C0743y(linkedHashSet2);
            c0743y2.f13062a = S6;
            interfaceC1173Q = c0743y2;
        }
        if (interfaceC1173Q != null) {
            c0743y = interfaceC1173Q;
        }
        return c0743y.a();
    }

    public final e0 a(Tk.c type) {
        e0 a2;
        Intrinsics.d(type, "type");
        if (!(type instanceof AbstractC0744z)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        e0 A9 = ((AbstractC0744z) type).A();
        if (A9 instanceof F) {
            a2 = b((F) A9);
        } else {
            if (!(A9 instanceof AbstractC0738t)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC0738t abstractC0738t = (AbstractC0738t) A9;
            F f6 = abstractC0738t.f13055c;
            F f10 = abstractC0738t.f13054b;
            F b7 = b(f10);
            F b8 = b(f6);
            a2 = (b7 == f10 && b8 == f6) ? A9 : C.a(b7, b8);
        }
        Nk.b bVar = new Nk.b(1, 4, this);
        AbstractC0744z f11 = AbstractC0722c.f(A9);
        return AbstractC0722c.B(a2, f11 != null ? (AbstractC0744z) bVar.invoke(f11) : null);
    }
}
