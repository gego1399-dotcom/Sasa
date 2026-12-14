package U;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p0.C4557b;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15927a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f15928b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4557b f15929c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15930d;

    public /* synthetic */ h(InterfaceC4837r interfaceC4837r, C4557b c4557b, int i10, int i11) {
        this.f15927a = i11;
        this.f15928b = interfaceC4837r;
        this.f15929c = c4557b;
        this.f15930d = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f15927a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                io.sentry.config.a.k(this.f15928b, this.f15929c, interfaceC3500o, C3474b.t(this.f15930d | 1));
                break;
            case 1:
                io.sentry.config.a.j(this.f15928b, this.f15929c, interfaceC3500o, C3474b.t(this.f15930d | 1));
                break;
            case 2:
                o.d(this.f15928b, this.f15929c, interfaceC3500o, C3474b.t(this.f15930d | 1));
                break;
            case 3:
                jc.g.e(this.f15928b, this.f15929c, interfaceC3500o, C3474b.t(this.f15930d | 1));
                break;
            default:
                jc.g.d(this.f15928b, this.f15929c, interfaceC3500o, C3474b.t(this.f15930d | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
