package R9;

import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13812a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W9.p f13813b;

    public /* synthetic */ a(W9.p pVar, int i10) {
        this.f13812a = i10;
        this.f13813b = pVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f13812a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    W9.p pVar = this.f13813b;
                    Ol.d.c(pVar.f17848a, pVar.f17849b, c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                    W9.p pVar2 = this.f13813b;
                    Ol.d.c(pVar2.f17848a, pVar2.f17849b, c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
