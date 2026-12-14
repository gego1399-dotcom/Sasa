package D;

import Q0.InterfaceC0716w;
import h0.H0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import z0.C5364b;

/* loaded from: classes3.dex */
public final /* synthetic */ class c0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2882a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f2883b;

    public /* synthetic */ c0(d0 d0Var, int i10) {
        this.f2882a = i10;
        this.f2883b = d0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f2882a) {
            case 0:
                this.f2883b.M0();
                return Unit.INSTANCE;
            case 1:
                return new C5364b(this.f2883b.f2895w);
            default:
                InterfaceC0716w interfaceC0716w = (InterfaceC0716w) ((H0) this.f2883b.u).getValue();
                return new C5364b(interfaceC0716w != null ? interfaceC0716w.O(0L) : 9205357640488583168L);
        }
    }
}
