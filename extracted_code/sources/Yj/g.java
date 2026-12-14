package Yj;

import Qk.AbstractC0744z;
import Qk.a0;
import Wk.w;
import ak.InterfaceC1170N;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import bk.C1535g;
import bk.InterfaceC1536h;
import dk.AbstractC3023t;
import dk.C3022s;
import dk.L;
import dk.S;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import za.i;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class g extends L {
    public g(InterfaceC1191j interfaceC1191j, g gVar, int i10, boolean z5) {
        super(interfaceC1191j, gVar, C1535g.f23178a, w.f18083g, i10, InterfaceC1170N.f20014i0);
        this.m = true;
        this.u = z5;
        this.f42900v = false;
    }

    @Override // dk.L, dk.AbstractC3023t
    public final AbstractC3023t f3(int i10, InterfaceC1191j newOwner, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h annotations, C5435f c5435f) {
        Intrinsics.d(newOwner, "newOwner");
        AbstractC3533l.p(i10, "kind");
        Intrinsics.d(annotations, "annotations");
        return new g(newOwner, (g) interfaceC1201t, i10, this.u);
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1201t
    public final boolean g0() {
        return false;
    }

    @Override // dk.AbstractC3023t
    public final AbstractC3023t g3(C3022s c3022s) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        C5435f c5435f;
        g gVar = (g) super.g3(c3022s);
        if (gVar == null) {
            return null;
        }
        List o02 = gVar.o0();
        Intrinsics.c(o02, "substituted.valueParameters");
        List list = o02;
        if ((list instanceof Collection) && list.isEmpty()) {
            return gVar;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0744z type = ((S) it.next()).getType();
            Intrinsics.c(type, "it.type");
            if (i.u(type) != null) {
                List o03 = gVar.o0();
                Intrinsics.c(o03, "substituted.valueParameters");
                List list2 = o03;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    AbstractC0744z type2 = ((S) it2.next()).getType();
                    Intrinsics.c(type2, "it.type");
                    arrayList.add(i.u(type2));
                }
                int size = gVar.o0().size() - arrayList.size();
                boolean z5 = true;
                if (size == 0) {
                    List valueParameters = gVar.o0();
                    Intrinsics.c(valueParameters, "valueParameters");
                    ArrayList O02 = CollectionsKt.O0(arrayList, valueParameters);
                    if (O02.isEmpty()) {
                        return gVar;
                    }
                    Iterator it3 = O02.iterator();
                    while (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        if (!Intrinsics.areEqual((C5435f) pair.f50799a, ((S) pair.f50800b).getName())) {
                        }
                    }
                    return gVar;
                }
                List valueParameters2 = gVar.o0();
                Intrinsics.c(valueParameters2, "valueParameters");
                List<S> list3 = valueParameters2;
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                for (S s6 : list3) {
                    C5435f name = s6.getName();
                    Intrinsics.c(name, "it.name");
                    int i10 = s6.f42811f;
                    int i11 = i10 - size;
                    if (i11 >= 0 && (c5435f = (C5435f) arrayList.get(i11)) != null) {
                        name = c5435f;
                    }
                    arrayList2.add(s6.d3(gVar, name, i10));
                }
                C3022s j32 = gVar.j3(a0.f13017b);
                if (!arrayList.isEmpty()) {
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        if (((C5435f) it4.next()) == null) {
                            break;
                        }
                    }
                }
                z5 = false;
                j32.f42880v = Boolean.valueOf(z5);
                j32.f42868g = arrayList2;
                j32.f42866e = gVar.c3();
                AbstractC3023t g32 = super.g3(j32);
                Intrinsics.checkNotNull(g32);
                return g32;
            }
        }
        return gVar;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1205x
    public final boolean isExternal() {
        return false;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1201t
    public final boolean isInline() {
        return false;
    }
}
