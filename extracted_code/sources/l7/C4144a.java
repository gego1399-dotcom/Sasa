package l7;

import a4.C1123a;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import rh.InterfaceC4723b;

/* renamed from: l7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4144a implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51286a;

    /* renamed from: b, reason: collision with root package name */
    public final C1123a f51287b;

    public /* synthetic */ C4144a(C1123a c1123a, int i10) {
        this.f51286a = i10;
        this.f51287b = c1123a;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f51286a) {
            case 0:
                P9.m mVar = new P9.m(2);
                P9.m mVar2 = new P9.m(1);
                this.f51287b.getClass();
                return new V9.e(mVar2, mVar, new V9.g(new P9.m(2)));
            default:
                this.f51287b.getClass();
                PrimitiveStateFlowRepository.Companion.getClass();
                return new B9.j(null);
        }
    }
}
