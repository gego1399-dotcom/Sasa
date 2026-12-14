package Ok;

import Mk.C;
import Qk.AbstractC0744z;
import bk.InterfaceC1536h;
import dk.AbstractC3007c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import uk.Q;
import uk.W;

/* loaded from: classes4.dex */
public final class u extends AbstractC3007c {

    /* renamed from: k, reason: collision with root package name */
    public final B9.g f11563k;

    /* renamed from: l, reason: collision with root package name */
    public final W f11564l;
    public final a m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public u(B9.g r11, uk.W r12, int r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r11.f1728b
            Mk.i r0 = (Mk.i) r0
            Pk.l r2 = r0.f10372a
            java.lang.Object r0 = r11.f1730d
            r3 = r0
            ak.j r3 = (ak.InterfaceC1191j) r3
            java.lang.Object r0 = r11.f1729c
            wk.e r0 = (wk.InterfaceC5126e) r0
            int r1 = r12.f56135e
            zk.f r5 = jc.g.y(r0, r1)
            uk.V r0 = r12.f56137g
            java.lang.String r1 = "proto.variance"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            int r0 = r0.ordinal()
            r1 = 2
            if (r0 == 0) goto L31
            r4 = 1
            if (r0 == r4) goto L30
            if (r0 != r1) goto L2a
            r6 = r4
            goto L32
        L2a:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L30:
            r1 = 3
        L31:
            r6 = r1
        L32:
            boolean r7 = r12.f56136f
            ak.O r9 = ak.C1171O.f20016c
            bk.f r4 = bk.C1535g.f23178a
            r1 = r10
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.f11563k = r11
            r1.f11564l = r12
            Ok.a r11 = new Ok.a
            A.D r12 = new A.D
            r13 = 13
            r12.<init>(r13, r10)
            r11.<init>(r2, r12)
            r1.m = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ok.u.<init>(B9.g, uk.W, int):void");
    }

    @Override // dk.AbstractC3012h
    public final void e3(AbstractC0744z type) {
        Intrinsics.d(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }

    @Override // dk.AbstractC3012h
    public final List f3() {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        B9.g gVar = this.f11563k;
        I3.k typeTable = (I3.k) gVar.f1731e;
        W w6 = this.f11564l;
        Intrinsics.d(w6, "<this>");
        Intrinsics.d(typeTable, "typeTable");
        List list = w6.f56138h;
        if (list.isEmpty()) {
            list = null;
        }
        if (list == null) {
            List upperBoundIdList = w6.f56139i;
            Intrinsics.c(upperBoundIdList, "upperBoundIdList");
            List<Integer> list2 = upperBoundIdList;
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault2);
            for (Integer it : list2) {
                Intrinsics.c(it, "it");
                arrayList.add(typeTable.b(it.intValue()));
            }
            list = arrayList;
        }
        if (list.isEmpty()) {
            return kotlin.collections.o.h(Gk.e.e(this).n());
        }
        List list3 = list;
        C c2 = (C) gVar.f1735i;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c2.g((Q) it2.next()));
        }
        return arrayList2;
    }

    @Override // B.O0, bk.InterfaceC1529a
    public final InterfaceC1536h getAnnotations() {
        return this.m;
    }
}
