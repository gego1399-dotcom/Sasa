package K;

import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class g implements Kj.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4557b f8678a;

    public g(C4557b c4557b) {
        this.f8678a = c4557b;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        d dVar = (d) obj;
        ((Number) obj2).intValue();
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj3;
        int intValue = ((Number) obj4).intValue();
        if ((intValue & 6) == 0) {
            intValue |= ((C3507s) interfaceC3500o).f(dVar) ? 4 : 2;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 131) != 130)) {
            this.f8678a.invoke(dVar, c3507s, Integer.valueOf(intValue & 14));
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
