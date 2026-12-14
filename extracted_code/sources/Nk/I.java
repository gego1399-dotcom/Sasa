package nk;

import Qk.AbstractC0744z;
import Qk.c0;
import dc.C2914i0;
import dk.AbstractC3007c;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jk.EnumC3973b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import rk.C4731c;
import rk.C4743o;
import rk.C4746r;

/* loaded from: classes4.dex */
public final class I extends AbstractC3007c {

    /* renamed from: k, reason: collision with root package name */
    public final Km.f f53211k;

    /* renamed from: l, reason: collision with root package name */
    public final gk.F f53212l;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public I(Km.f r11, gk.F r12, int r13, ak.InterfaceC1192k r14) {
        /*
            r10 = this;
            java.lang.String r0 = "javaTypeParameter"
            kotlin.jvm.internal.Intrinsics.d(r12, r0)
            java.lang.Object r0 = r11.f9360b
            mk.a r0 = (mk.C4327a) r0
            Pk.o r2 = r0.f52081a
            mk.c r4 = new mk.c
            r1 = 0
            r4.<init>(r11, r12, r1)
            java.lang.reflect.TypeVariable r1 = r12.f45482a
            java.lang.String r1 = r1.getName()
            zk.f r5 = zk.C5435f.e(r1)
            r7 = 0
            ak.O r9 = r0.m
            r6 = 1
            r1 = r10
            r8 = r13
            r3 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.f53211k = r11
            r1.f53212l = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nk.I.<init>(Km.f, gk.F, int, ak.k):void");
    }

    @Override // dk.AbstractC3012h
    public final List d3(List bounds) {
        int collectionSizeOrDefault;
        C4731c c4731c;
        Intrinsics.d(bounds, "bounds");
        Km.f fVar = this.f53211k;
        C4731c c4731c2 = ((C4327a) fVar.f9360b).f52096r;
        c4731c2.getClass();
        List<AbstractC0744z> list = bounds;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (AbstractC0744z abstractC0744z : list) {
            C4743o predicate = C4743o.f54672c;
            Intrinsics.d(abstractC0744z, "<this>");
            Intrinsics.d(predicate, "predicate");
            if (c0.d(abstractC0744z, predicate, null)) {
                c4731c = c4731c2;
            } else {
                c4731c = c4731c2;
                AbstractC0744z b7 = c4731c.b(new C4746r(this, false, fVar, EnumC3973b.TYPE_PARAMETER_BOUNDS, false), abstractC0744z, CollectionsKt.emptyList(), null, false);
                if (b7 != null) {
                    abstractC0744z = b7;
                }
            }
            arrayList.add(abstractC0744z);
            c4731c2 = c4731c;
        }
        return arrayList;
    }

    @Override // dk.AbstractC3012h
    public final void e3(AbstractC0744z type) {
        Intrinsics.d(type, "type");
    }

    @Override // dk.AbstractC3012h
    public final List f3() {
        int collectionSizeOrDefault;
        Type[] bounds = this.f53212l.f45482a.getBounds();
        Intrinsics.c(bounds, "typeVariable.bounds");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new gk.t(type));
        }
        gk.t tVar = (gk.t) CollectionsKt.t0(arrayList);
        Collection collection = arrayList;
        if (Intrinsics.areEqual(tVar != null ? tVar.f45515a : null, Object.class)) {
            collection = CollectionsKt.emptyList();
        }
        Collection collection2 = collection;
        boolean isEmpty = collection2.isEmpty();
        Km.f fVar = this.f53211k;
        if (isEmpty) {
            return kotlin.collections.o.h(Qk.C.a(((C4327a) fVar.f9360b).f52093o.i().e(), ((C4327a) fVar.f9360b).f52093o.i().n()));
        }
        Collection collection3 = collection2;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(collection3, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = collection3.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C2914i0) fVar.f9364f).v((gk.t) it.next(), com.bumptech.glide.c.M(2, false, this, 3)));
        }
        return arrayList2;
    }
}
