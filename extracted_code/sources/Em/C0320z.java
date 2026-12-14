package Em;

import Vl.C1019j;
import Vl.InterfaceC1021l;
import java.io.IOException;

/* renamed from: Em.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0320z extends Vl.r {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f4476b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0320z(A a2, InterfaceC1021l interfaceC1021l) {
        super(interfaceC1021l);
        this.f4476b = a2;
    }

    @Override // Vl.r, Vl.K
    public final long J1(C1019j c1019j, long j10) {
        try {
            return super.J1(c1019j, j10);
        } catch (IOException e10) {
            this.f4476b.f4317d = e10;
            throw e10;
        }
    }
}
