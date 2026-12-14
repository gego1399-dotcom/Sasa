package Mk;

import ak.InterfaceC1170N;
import kotlin.jvm.internal.Intrinsics;
import wk.InterfaceC5126e;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class u extends v {

    /* renamed from: e, reason: collision with root package name */
    public final C5432c f10426e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(C5432c fqName, InterfaceC5126e nameResolver, I3.k typeTable, InterfaceC1170N interfaceC1170N) {
        super(nameResolver, typeTable, interfaceC1170N, 0);
        Intrinsics.d(fqName, "fqName");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        this.f10426e = fqName;
    }

    @Override // Mk.v
    public final C5432c a() {
        return this.f10426e;
    }
}
