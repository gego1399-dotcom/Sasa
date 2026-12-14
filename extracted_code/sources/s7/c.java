package S7;

import D.C0230c;
import Rj.InterfaceC0851g;
import aa.C1135a;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.W;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.k;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15038a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f15039b;

    public /* synthetic */ c(d dVar) {
        this.f15039b = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f15038a) {
            case 0:
                d dVar = this.f15039b;
                e eVar = dVar.f15040a;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    C1135a c1135a = ((W9.e) eVar.f15047e.getState()).f17819b;
                    Y9.a aVar = ((W9.e) eVar.f15047e.getState()).f17818a;
                    e eVar2 = dVar.f15040a;
                    boolean h6 = c3507s.h(eVar2);
                    Object K5 = c3507s.K();
                    W w6 = C3498n.f45850a;
                    if (h6 || K5 == w6) {
                        C0230c c0230c = new C0230c(1, eVar2, e.class, "onInputTextChanged", "onInputTextChanged(Ljava/lang/String;)V", 0, 4);
                        c3507s.g0(c0230c);
                        K5 = c0230c;
                    }
                    Function1 function1 = (Function1) ((InterfaceC0851g) K5);
                    e eVar3 = dVar.f15040a;
                    boolean h10 = c3507s.h(eVar3);
                    Object K9 = c3507s.K();
                    if (h10 || K9 == w6) {
                        C0230c c0230c2 = new C0230c(1, eVar3, e.class, "onFocusChanged", "onFocusChanged(Z)V", 0, 5);
                        c3507s.g0(c0230c2);
                        K9 = c0230c2;
                    }
                    k.e(c1135a, aVar, function1, (Function1) ((InterfaceC0851g) K9), "card_cvv_input", c3507s, 24576, 0);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                this.f15039b.a((InterfaceC3500o) obj, C3474b.t(1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ c(d dVar, int i10) {
        this.f15039b = dVar;
    }
}
