package I;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* renamed from: I.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0469l implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6834a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f6835b;

    public /* synthetic */ C0469l(InterfaceC4837r interfaceC4837r, int i10, int i11) {
        this.f6834a = i11;
        this.f6835b = interfaceC4837r;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f6834a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                AbstractC0471n.a(this.f6835b, interfaceC3500o, C3474b.t(1));
                break;
            default:
                za.i.b(this.f6835b, interfaceC3500o, C3474b.t(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
