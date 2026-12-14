package D;

import S0.AbstractC0882q;
import S0.InterfaceC0879n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: D.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0228a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2875a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0236i f2876b;

    public /* synthetic */ C0228a(AbstractC0236i abstractC0236i, int i10) {
        this.f2875a = i10;
        this.f2876b = abstractC0236i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InterfaceC0879n interfaceC0879n;
        switch (this.f2875a) {
            case 0:
                h0.C c2 = androidx.compose.foundation.c.f20697a;
                AbstractC0236i abstractC0236i = this.f2876b;
                X x10 = (X) AbstractC0882q.e(abstractC0236i, c2);
                if (!(x10 instanceof b0)) {
                    H.b.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. You can also use ComposeFoundationFlags.isNonComposedClickableEnabled to temporarily opt-out; note that this flag will be removed in a future release and is only intended to be a temporary migration aid. The Indication instance provided here was: " + x10);
                }
                b0 b0Var = abstractC0236i.f2934y;
                b0 b0Var2 = (b0) x10;
                abstractC0236i.f2934y = b0Var2;
                if (b0Var != null && !Intrinsics.areEqual(b0Var2, b0Var) && ((interfaceC0879n = abstractC0236i.f2918A) != null || !abstractC0236i.f2924G)) {
                    if (interfaceC0879n != null) {
                        abstractC0236i.L0(interfaceC0879n);
                    }
                    abstractC0236i.f2918A = null;
                    abstractC0236i.S0();
                }
                return Unit.INSTANCE;
            default:
                this.f2876b.f2932w.invoke();
                return Boolean.TRUE;
        }
    }
}
