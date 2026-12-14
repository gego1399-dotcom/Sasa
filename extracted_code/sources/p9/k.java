package P9;

import Ig.r;
import a4.C1123a;
import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import kotlin.jvm.internal.Intrinsics;
import r8.C4701b;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class k implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12415a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4725d f12416b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4725d f12417c;

    public k(C1123a c1123a, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2) {
        this.f12416b = interfaceC4725d;
        this.f12417c = interfaceC4725d2;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f12415a) {
            case 0:
                return new j((PrimitiveStateFlowRepository) this.f12416b.get(), (PrimitiveSharedFlowRepository) this.f12417c.get());
            default:
                r errorResponseAdapter = (r) this.f12416b.get();
                Z7.a repository = (Z7.a) this.f12417c.get();
                Intrinsics.d(errorResponseAdapter, "errorResponseAdapter");
                Intrinsics.d(repository, "repository");
                return new C4701b(errorResponseAdapter, repository);
        }
    }

    public k(InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2) {
        this.f12416b = interfaceC4725d;
        this.f12417c = interfaceC4725d2;
    }
}
