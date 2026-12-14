package jk;

import Qk.AbstractC0744z;
import Qk.a0;
import ak.InterfaceC1183b;
import ak.InterfaceC1186e;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ok.C4539d;
import ok.C4541f;

/* renamed from: jk.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3985n implements Ck.g {
    @Override // Ck.g
    public final int a(InterfaceC1183b superDescriptor, InterfaceC1183b subDescriptor, InterfaceC1186e interfaceC1186e) {
        Intrinsics.d(superDescriptor, "superDescriptor");
        Intrinsics.d(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof lk.e)) {
            return 4;
        }
        lk.e eVar = (lk.e) subDescriptor;
        if (!eVar.getTypeParameters().isEmpty()) {
            return 4;
        }
        Ck.l i10 = Ck.m.i(superDescriptor, subDescriptor);
        if ((i10 != null ? i10.c() : 0) != 0) {
            return 4;
        }
        List o02 = eVar.o0();
        Intrinsics.c(o02, "subDescriptor.valueParameters");
        al.x n22 = al.m.n2(CollectionsKt.A(o02), C3984m.f50244c);
        AbstractC0744z abstractC0744z = eVar.f42888g;
        Intrinsics.checkNotNull(abstractC0744z);
        al.h i22 = al.m.i2(ArraysKt.p(new al.k[]{n22, new al.s(0, abstractC0744z)}));
        dk.u uVar = eVar.f42890i;
        List elements = CollectionsKt.X(uVar != null ? uVar.getType() : null);
        Intrinsics.d(elements, "elements");
        al.g gVar = new al.g(al.m.i2(ArraysKt.p(new al.k[]{i22, CollectionsKt.A(elements)})));
        while (gVar.hasNext()) {
            AbstractC0744z abstractC0744z2 = (AbstractC0744z) gVar.next();
            if (!abstractC0744z2.t().isEmpty() && !(abstractC0744z2.A() instanceof C4541f)) {
                return 4;
            }
        }
        InterfaceC1183b interfaceC1183b = (InterfaceC1183b) superDescriptor.c(new a0(new C4539d()));
        if (interfaceC1183b == null) {
            return 4;
        }
        if (interfaceC1183b instanceof dk.L) {
            dk.L l10 = (dk.L) interfaceC1183b;
            if (!l10.getTypeParameters().isEmpty()) {
                interfaceC1183b = l10.j2().E(CollectionsKt.emptyList()).build();
                Intrinsics.checkNotNull(interfaceC1183b);
            }
        }
        int c2 = Ck.m.f2781c.n(interfaceC1183b, subDescriptor, false).c();
        AbstractC3533l.z(c2, "DEFAULT.isOverridableByW…Descriptor, false).result");
        return AbstractC3983l.f50243a[AbstractC3328c.d(c2)] == 1 ? 1 : 4;
    }

    @Override // Ck.g
    public final int b() {
        return 2;
    }
}
