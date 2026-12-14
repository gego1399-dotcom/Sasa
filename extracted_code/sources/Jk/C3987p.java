package jk;

import ak.InterfaceC1168L;
import ak.InterfaceC1183b;
import ak.InterfaceC1186e;
import kotlin.jvm.internal.Intrinsics;
import x8.AbstractC5192a;

/* renamed from: jk.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3987p implements Ck.g {
    @Override // Ck.g
    public final int a(InterfaceC1183b superDescriptor, InterfaceC1183b subDescriptor, InterfaceC1186e interfaceC1186e) {
        Intrinsics.d(superDescriptor, "superDescriptor");
        Intrinsics.d(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof InterfaceC1168L) || !(superDescriptor instanceof InterfaceC1168L)) {
            return 4;
        }
        InterfaceC1168L interfaceC1168L = (InterfaceC1168L) subDescriptor;
        InterfaceC1168L interfaceC1168L2 = (InterfaceC1168L) superDescriptor;
        if (!Intrinsics.areEqual(interfaceC1168L.getName(), interfaceC1168L2.getName())) {
            return 4;
        }
        if (AbstractC5192a.F(interfaceC1168L) && AbstractC5192a.F(interfaceC1168L2)) {
            return 1;
        }
        return (AbstractC5192a.F(interfaceC1168L) || AbstractC5192a.F(interfaceC1168L2)) ? 3 : 4;
    }

    @Override // Ck.g
    public final int b() {
        return 3;
    }
}
