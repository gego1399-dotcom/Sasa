package Zj;

import ak.InterfaceC1206y;
import dk.AbstractC3003C;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class k extends AbstractC3003C {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f19367g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(InterfaceC1206y module, C5432c fqName, int i10) {
        super(module, fqName);
        this.f19367g = i10;
        switch (i10) {
            case 1:
                Intrinsics.d(module, "module");
                Intrinsics.d(fqName, "fqName");
                super(module, fqName);
                break;
            default:
                break;
        }
    }

    @Override // ak.InterfaceC1160D
    public final /* bridge */ /* synthetic */ Jk.o n0() {
        switch (this.f19367g) {
        }
        return Jk.n.f8587b;
    }
}
