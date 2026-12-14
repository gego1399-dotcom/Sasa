package J9;

import com.checkout.components.rememberme.di.DiComponent;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class l implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8342a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DiComponent f8343b;

    public /* synthetic */ l(DiComponent diComponent, int i10, int i11) {
        this.f8342a = i11;
        this.f8343b = diComponent;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f8342a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                io.sentry.config.a.o(this.f8343b, interfaceC3500o, C3474b.t(1));
                break;
            case 1:
                kotlin.jvm.internal.j.i(this.f8343b, interfaceC3500o, C3474b.t(1));
                break;
            case 2:
                kotlin.jvm.internal.j.g(this.f8343b, interfaceC3500o, C3474b.t(1));
                break;
            default:
                q1.q.a(this.f8343b, interfaceC3500o, C3474b.t(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
