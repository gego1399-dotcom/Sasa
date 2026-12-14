package Ok;

import ak.InterfaceC1160D;
import ak.InterfaceC1188g;
import ck.InterfaceC1664c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class q extends p {

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC1160D f11539g;

    /* renamed from: h, reason: collision with root package name */
    public final String f11540h;

    /* renamed from: i, reason: collision with root package name */
    public final C5432c f11541i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q(ak.InterfaceC1160D r10, uk.C r11, wk.InterfaceC5126e r12, wk.AbstractC5122a r13, sk.C4811g r14, Mk.i r15, java.lang.String r16, kotlin.jvm.functions.Function0 r17) {
        /*
            r9 = this;
            r7 = r16
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.Intrinsics.d(r11, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.Intrinsics.d(r12, r0)
            java.lang.String r0 = "metadataVersion"
            kotlin.jvm.internal.Intrinsics.d(r13, r0)
            java.lang.String r0 = "components"
            r1 = r15
            kotlin.jvm.internal.Intrinsics.d(r15, r0)
            java.lang.String r0 = "debugName"
            kotlin.jvm.internal.Intrinsics.d(r7, r0)
            java.lang.String r0 = "classNames"
            r8 = r17
            kotlin.jvm.internal.Intrinsics.d(r8, r0)
            I3.k r3 = new I3.k
            uk.X r0 = r11.f55969g
            java.lang.String r4 = "proto.typeTable"
            kotlin.jvm.internal.Intrinsics.c(r0, r4)
            r3.<init>(r0)
            wk.f r0 = wk.C5127f.f57126a
            uk.e0 r0 = r11.f55970h
            java.lang.String r4 = "proto.versionRequirementTable"
            kotlin.jvm.internal.Intrinsics.c(r0, r4)
            wk.f r4 = pi.AbstractC4599j.h(r0)
            r2 = r12
            r5 = r13
            r6 = r14
            r0 = r1
            r1 = r10
            B9.g r0 = r0.a(r1, r2, r3, r4, r5, r6)
            java.util.List r2 = r11.f55966d
            java.lang.String r1 = "proto.functionList"
            kotlin.jvm.internal.Intrinsics.c(r2, r1)
            java.util.List r3 = r11.f55967e
            java.lang.String r1 = "proto.propertyList"
            kotlin.jvm.internal.Intrinsics.c(r3, r1)
            java.util.List r4 = r11.f55968f
            java.lang.String r1 = "proto.typeAliasList"
            kotlin.jvm.internal.Intrinsics.c(r4, r1)
            r1 = r0
            r5 = r8
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r9.f11539g = r10
            r9.f11540h = r7
            r1 = r10
            dk.C r1 = (dk.AbstractC3003C) r1
            zk.c r1 = r1.f42759e
            r9.f11541i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ok.q.<init>(ak.D, uk.C, wk.e, wk.a, sk.g, Mk.i, java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    @Override // Ok.p, Jk.p, Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        Mj.a.N(((Mk.i) this.f11535b.f1728b).f10380i, location, this.f11539g, name);
        return super.b(name, location);
    }

    @Override // Jk.p, Jk.q
    public final Collection e(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        Collection i10 = i(kindFilter, nameFilter);
        Iterable iterable = ((Mk.i) this.f11535b.f1728b).f10382k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InterfaceC1664c) it.next()).c(this.f11541i));
        }
        return CollectionsKt.h0(i10, arrayList);
    }

    @Override // Ok.p
    public final void h(ArrayList arrayList, Function1 nameFilter) {
        Intrinsics.d(nameFilter, "nameFilter");
    }

    @Override // Ok.p
    public final C5431b l(C5435f name) {
        Intrinsics.d(name, "name");
        return new C5431b(this.f11541i, name);
    }

    @Override // Ok.p
    public final Set n() {
        return kotlin.collections.u.f50854a;
    }

    @Override // Ok.p
    public final Set o() {
        return kotlin.collections.u.f50854a;
    }

    @Override // Ok.p
    public final Set p() {
        return kotlin.collections.u.f50854a;
    }

    @Override // Ok.p
    public final boolean q(C5435f name) {
        Intrinsics.d(name, "name");
        if (super.q(name)) {
            return true;
        }
        Iterable iterable = ((Mk.i) this.f11535b.f1728b).f10382k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1664c) it.next()).a(this.f11541i, name)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f11540h;
    }
}
